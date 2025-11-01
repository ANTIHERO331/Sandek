package net.sandek.main.registry;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.fabric.api.event.player.*;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.event.GameEvent;
import net.sandek.api.TickedUsage;
import net.sandek.block.SandekBlocks;
import net.sandek.block.TerracottaOvenBlock;
import net.sandek.item.SandekItems;
import net.sandek.item.property.GemXpRewards;
import net.sandek.world.SandekGameRules;

import java.util.Map;

public class SandekEventHandler {
    public static final Map<Item, Block> DYE_TO_FURNACE = ImmutableMap.<Item, Block>builder()
            .put(Items.WHITE_DYE, SandekBlocks.WHITE_TERRACOTTA_OVEN)
            .put(Items.ORANGE_DYE, SandekBlocks.ORANGE_TERRACOTTA_OVEN)
            .put(Items.MAGENTA_DYE, SandekBlocks.MAGENTA_TERRACOTTA_OVEN)
            .put(Items.LIGHT_BLUE_DYE, SandekBlocks.LIGHT_BLUE_TERRACOTTA_OVEN)
            .put(Items.YELLOW_DYE, SandekBlocks.YELLOW_TERRACOTTA_OVEN)
            .put(Items.LIME_DYE, SandekBlocks.LIME_TERRACOTTA_OVEN)
            .put(Items.PINK_DYE, SandekBlocks.PINK_TERRACOTTA_OVEN)
            .put(Items.GRAY_DYE, SandekBlocks.GRAY_TERRACOTTA_OVEN)
            .put(Items.LIGHT_GRAY_DYE, SandekBlocks.LIGHT_GRAY_TERRACOTTA_OVEN)
            .put(Items.CYAN_DYE, SandekBlocks.CYAN_TERRACOTTA_OVEN)
            .put(Items.PURPLE_DYE, SandekBlocks.PURPLE_TERRACOTTA_OVEN)
            .put(Items.BLUE_DYE, SandekBlocks.BLUE_TERRACOTTA_OVEN)
            .put(Items.BROWN_DYE, SandekBlocks.BROWN_TERRACOTTA_OVEN)
            .put(Items.GREEN_DYE, SandekBlocks.GREEN_TERRACOTTA_OVEN)
            .put(Items.RED_DYE, SandekBlocks.RED_TERRACOTTA_OVEN)
            .put(Items.BLACK_DYE, SandekBlocks.BLACK_TERRACOTTA_OVEN).build();

    private static void initEvents() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            ItemStack itemStack = player.getStackInHand(hand);
            if (itemStack.isEmpty() || !itemStack.isIn(ConventionalItemTags.DYES) || world.isClient)
                return ActionResult.PASS;

            BlockPos pos = hitResult.getBlockPos();
            BlockState originState = world.getBlockState(pos);
            Block newBlock = DYE_TO_FURNACE.get(itemStack.getItem());
            if (newBlock != null && originState.getBlock() instanceof TerracottaOvenBlock && !originState.isOf(newBlock)) {
                world.setBlockState(pos, newBlock.getStateWithProperties(originState));
                player.getStackInHand(hand).decrement(1);
                return ActionResult.SUCCESS;
            }

            return ActionResult.PASS;
        });

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            ItemStack stack = player.getMainHandStack().copyWithCount(1);

            if (player.getMainHandStack().isEmpty()
                    && entity instanceof HostileEntity hostileEntity
                    && world.getDifficulty() == Difficulty.HARD
                    && world.random.nextDouble() < 0.2) {
                DamageSource source = world.getDamageSources().mobAttack(hostileEntity);
                player.damage(source, 1);
                return ActionResult.PASS;
            }

            boolean notifiesEffect = false;
            if (stack.isOf(Items.STICK) && world.random.nextDouble() < 0.02f) {
                player.getMainHandStack().decrement(1);
                notifiesEffect = true;
            } else if (stack.isOf(Items.BONE) && world.random.nextDouble() < 0.01f) {
                player.getMainHandStack().decrement(1);
                notifiesEffect = true;
            } else if (stack.isOf(Items.BAMBOO) && world.random.nextDouble() < 0.06f) {
                player.getMainHandStack().decrement(1);
                notifiesEffect = true;
            }

            if (notifiesEffect) {
                player.spawnItemParticles(stack, 3);
                player.playSound(SoundEvents.ENTITY_ITEM_BREAK);
            }

            return ActionResult.PASS;
        });

        UseItemCallback.EVENT.register((playerEntity, world, hand) -> {
            ItemStack stack = playerEntity.getStackInHand(hand);
            if (stack.isIn(ConventionalItemTags.GEMS)
                    && GemXpRewards.canConvert(stack.getItem())
                    && ((TickedUsage) playerEntity).sandek$getLastUsedTicks() > world.getGameRules().getInt(SandekGameRules.ITEM_USE_COOLDOWN)) {
                ((TickedUsage) playerEntity).sandek$resetLastUsedTicks();

                playerEntity.addExperience(GemXpRewards.get(stack.getItem()));
                playerEntity.spawnItemParticles(stack, 6);
                playerEntity.playSound(SoundEvents.BLOCK_GLASS_BREAK, 0.1f, 0.25f);
                ItemUsage.exchangeStack(stack, playerEntity, ItemStack.EMPTY);

                return TypedActionResult.success(stack, world.isClient);
            }

            return TypedActionResult.pass(stack);
        });

        UseItemCallback.EVENT.register((user, world, hand) -> {
            ItemStack itemStack = user.getStackInHand(hand);
            if (!itemStack.isOf(Items.BOWL)) return TypedActionResult.pass(itemStack);

            Vec3d vec3d = user.getEyePos();
            Vec3d vec3d2 = vec3d.add(user.getRotationVector(user.getPitch(), user.getYaw()).multiply(user.getBlockInteractionRange()));
            BlockHitResult blockHitResult = world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.SOURCE_ONLY, user));
            if (blockHitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos blockPos = blockHitResult.getBlockPos();
                if (!world.canPlayerModifyAt(user, blockPos)) {
                    return TypedActionResult.pass(itemStack);
                }

                if (world.getFluidState(blockPos).isIn(FluidTags.WATER)) {
                    world.playSound(user, user.getX(), user.getY(), user.getZ(), SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.NEUTRAL, 1.0F, 1.0F);
                    world.emitGameEvent(user, GameEvent.FLUID_PICKUP, blockPos);
                    ItemStack output = new ItemStack(SandekItems.WATER_BOWL, 1);
                    ItemStack stack = ItemUsage.exchangeStack(itemStack, user, output);
                    if (stack == output) {
                        if (!user.getInventory().insertStack(stack)) {
                            user.dropItem(output, false);
                        }
                    }
                    return TypedActionResult.success(stack, world.isClient);
                }
            }
            return TypedActionResult.pass(itemStack);
        });

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (entity.getType().equals(EntityType.COW)) {
                ItemStack stack = player.getStackInHand(hand);
                if (stack.isOf(Items.BOWL)) {
                    ItemStack usingBowl = player.getStackInHand(hand).split(1);
                    ItemStack milkBowl = new ItemStack(SandekItems.MILK_BOWL);
                    if (!player.giveItemStack(milkBowl)) player.dropStack(milkBowl);
                    return ActionResult.SUCCESS;
                }
            }
            return ActionResult.PASS;
        });
    }

    public static void init() {
        initEvents();
    }
}
