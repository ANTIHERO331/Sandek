package net.sandek.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.UseAction;

public interface Parryable {
    UseAction getUseAction(ItemStack stack);

    int getMaxUseTime(ItemStack stack, LivingEntity user);

    float getDamageDecreaseRate(Entity attacker);
}
