package net.sandek.item;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.api.TickedUsage;
import net.sandek.component.NutritionComponent;
import net.sandek.component.SandekComponentTypes;
import net.sandek.component.type.VanillaFoodNutritions;
import net.sandek.entity.player.SandekNutritionManager;
import net.sandek.world.SandekGameRules;

import java.util.function.UnaryOperator;

public class BeverageBowlItem extends Item {
    public BeverageBowlItem(Settings settings, UnaryOperator<NutritionComponent.Builder> operator) {
        super(settings.component(SandekComponentTypes.NUTRITION, operator.apply(NutritionComponent.builder().water(3.333f)).build()));
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos blockPos = context.getBlockPos();
        PlayerEntity playerEntity = context.getPlayer();
        ItemStack itemStack = context.getStack();
        BlockState blockState = world.getBlockState(blockPos);
        if (playerEntity != null && context.getSide() != Direction.DOWN && blockState.isIn(BlockTags.CONVERTABLE_TO_MUD)) {
            playerEntity.setStackInHand(context.getHand(), ItemUsage.exchangeStack(itemStack, playerEntity, new ItemStack(Items.BOWL)));
            playerEntity.incrementStat(Stats.USED.getOrCreateStat(itemStack.getItem()));
            world.playSound(null, blockPos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 1.0F, 1.0F);
            world.emitGameEvent(null, GameEvent.FLUID_PLACE, blockPos);
            world.setBlockState(blockPos, Blocks.MUD.getDefaultState());
            ((TickedUsage) playerEntity).sandek$resetLastUsedTicks();
            return ActionResult.success(world.isClient);
        } else return ActionResult.PASS;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        TickedUsage tickedUsage = (TickedUsage) user;
        if (tickedUsage.sandek$getLastUsedTicks() <= world.getGameRules().getInt(SandekGameRules.CONSUMING_COOLDOWN)) {
            return TypedActionResult.pass(user.getStackInHand(hand));
        }
        return ItemUsage.consumeHeldItem(world, user, hand);
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 32;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof PlayerEntity player) {
            if (!world.isClient) Criteria.CONSUME_ITEM.trigger((ServerPlayerEntity) player, stack);
            HungerManager hungerManager = player.getHungerManager();
            SandekNutritionManager nutritionManager = ((PlayerDataAccessor) player).getNutritionManager();
            FoodComponent foodComponent = stack.get(DataComponentTypes.FOOD);
            NutritionComponent nutritions = VanillaFoodNutritions.getNutritions(stack);

            if (foodComponent != null) {
                hungerManager.add(foodComponent.nutrition(), foodComponent.saturation());
            }
            if (nutritions != null) {
                nutritionManager.replenish(nutritions);
            }

            ItemStack output = new ItemStack(Items.BOWL, 1);
            user.emitGameEvent(GameEvent.DRINK);
            return ItemUsage.exchangeStack(stack, player, output);
        }

        return stack;
    }
}
