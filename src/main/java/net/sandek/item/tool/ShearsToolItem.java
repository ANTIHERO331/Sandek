package net.sandek.item.tool;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Shearable;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.*;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.minecraft.world.event.GameEvent;
import net.sandek.api.TickedUsage;
import net.sandek.block.BlockHardness;
import net.sandek.tags.SandekBlockTags;
import net.sandek.world.SandekGameRules;

public class ShearsToolItem extends ShearsItem {
    private final ToolMaterial material;

    public ShearsToolItem(ToolMaterial material, Settings settings) {
        super(settings);
        this.material = material;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        PlayerEntity player = context.getPlayer();
        TickedUsage tickedUsage = (TickedUsage) player;
        if (player == null || tickedUsage.sandek$getLastUsedTicks() <= world.getGameRules().getInt(SandekGameRules.ITEM_USE_COOLDOWN)) return ActionResult.PASS;

        BlockPos pos = context.getBlockPos();
        BlockState state = world.getBlockState(pos);
        if (state.isIn(SandekBlockTags.SHEARS_MINEABLE)) {
            ItemStack stack = context.getStack();
            FluidState fluidState = world.getFluidState(pos);
            stack.damage((int) (BlockHardness.get(state, world) * 100), player, LivingEntity.getSlotForHand(context.getHand()));
            world.syncWorldEvent(player, WorldEvents.BLOCK_BROKEN, pos, Block.getRawIdFromState(state));

            Block.dropStack(world, pos, new ItemStack(state.getBlock()));

            if (world.setBlockState(pos, fluidState.getBlockState(), Block.NOTIFY_ALL)) {
                world.emitGameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Emitter.of(player, state));
            }
            return ActionResult.SUCCESS;
        }

        return super.useOnBlock(context);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (entity instanceof Shearable shearable) {
            if (!entity.getWorld().isClient && shearable.isShearable()) {
                shearable.sheared(SoundCategory.PLAYERS);
                user.emitGameEvent(GameEvent.SHEAR, user);
                stack.damage(100, user, LivingEntity.getSlotForHand(hand));
                return ActionResult.SUCCESS;
            } else {
                return ActionResult.CONSUME;
            }
        } else {
            return ActionResult.PASS;
        }
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        if (state.isIn(SandekBlockTags.SHEARS_MINEABLE)) {
            return super.getMiningSpeed(stack, state) * material.getMiningSpeedMultiplier();
        } else return super.getMiningSpeed(stack, state);
    }

    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        if (state.isIn(SandekBlockTags.SHEARS_MINEABLE)) {
            if (!world.isClient) stack.damage((int) (BlockHardness.get(state, world) * 100), miner, EquipmentSlot.MAINHAND);
            return true;
        } else return false;
    }

    public ToolMaterial getMaterial() {
        return material;
    }
}
