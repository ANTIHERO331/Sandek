package net.sandek.mixin.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.SwordItem;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;
import net.sandek.item.Parryable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(SwordItem.class)
public abstract class SwordItemMixin extends Item implements Parryable {
    public SwordItemMixin(Settings settings) {
        super(settings);
    }

    @ModifyConstant(method = "postDamageEntity", constant = @Constant(intValue = 1))
    private int sandek$getDamageAmount(int constant) {
        return 100;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        ItemStack otherStack = user.getStackInHand(hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        if (otherStack.isEmpty() || !(otherStack.getItem() instanceof ShieldItem)) {
            user.setCurrentHand(hand);
            return TypedActionResult.consume(itemStack);
        }
        return TypedActionResult.pass(itemStack);
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.BLOCK;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 72000;
    }

    @Override
    public float getDamageDecreaseRate(Entity attacker) {
        return 0.5f;
    }

    @Override
    public int getBlockingDelay(ItemStack stack) {
        return 0;
    }

    @Override
    public SoundEvent getBlockingSound() {
        return SoundEvents.ENTITY_PLAYER_HURT;
    }
}
