package net.sandek.mixin.entity;

import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ShieldItem;
import net.sandek.main.Sandek;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DamageUtil.class)
public abstract class DamageUtilMixin {
    @Inject(method = "getDamageLeft", at = @At("HEAD"), cancellable = true)
    private static void sandek$getDamageLeft(LivingEntity armorWearer, float damageAmount, DamageSource damageSource, float armor, float armorToughness, CallbackInfoReturnable<Float> cir) {
        if (armorWearer.isUsingItem() && armorWearer.getStackInHand(armorWearer.getActiveHand()).getItem() instanceof ShieldItem) {
            cir.setReturnValue(damageAmount);
        } else {
            float damageLeft = damageAmount - armor * (1.0f + armorToughness / 25);
            if (damageLeft <= 0.0f) {
                damageLeft = 0;
                if (armorWearer.isPlayer()) {
                    damageLeft += armorWearer.getRandom().nextDouble() < (1 - damageAmount / armor) ? 0 : 1;
                } else {
                    damageLeft += 1;
                }
            }

            cir.setReturnValue(damageLeft);
        }
    }

    @Inject(method = "getInflictedDamage", at = @At("HEAD"), cancellable = true)
    private static void sandek$getInflictedDamage(float damageDealt, float protection, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(damageDealt);
    }
}
