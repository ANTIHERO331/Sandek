package net.sandek.mixin.entity.player;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Attackable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.sandek.item.Parryable;
import net.sandek.main.Sandek;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements Attackable {
    @Shadow public abstract ItemStack getStackInHand(Hand hand);

    @Shadow public abstract Hand getActiveHand();

    @Shadow public abstract boolean blockedByShield(DamageSource source);

    @Shadow public abstract void damageShield(float amount);

    @Shadow public abstract ItemStack getActiveItem();

    @Shadow public abstract boolean isUsingItem();

    @Shadow public abstract boolean isBlocking();

    @Shadow public abstract void tiltScreen(double deltaX, double deltaZ);

    @Shadow public abstract float getHealth();

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Redirect(method = "damage", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/LivingEntity;hurtTime:I", opcode = Opcodes.PUTFIELD))
    private void sandek$checkDamageAmount(LivingEntity instance, int value, @Local(argsOnly = true) float amount) {
        if (amount < 0.01f) instance.maxHurtTime = 0;
        else instance.maxHurtTime = 10;
        instance.hurtTime = instance.maxHurtTime;
    }

//    @ModifyVariable(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/damage/DamageSource;getAttacker()Lnet/minecraft/entity/Entity;"), argsOnly = true, index = 2)
//    private float sandek$applyBlocking(float amount, @Local(argsOnly = true) DamageSource source) {
//        float blockedDamage = 0.0f;
//
//        if (amount > 0.0f && blockedByShield(source)
//                && getActiveItem().getItem() instanceof Parryable parryable) {
//            damageShield(amount);
//
//            float decreased = amount * parryable.getDamageDecreaseRate((LivingEntity) (Object) this);
//            blockedDamage = decreased;
//
//            amount -= decreased;
//        }
//
//        return amount;
//    }

    @Redirect(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;blockedByShield(Lnet/minecraft/entity/damage/DamageSource;)Z"))
    private boolean sande$checkSpecific(LivingEntity instance, DamageSource source) {
        return instance.blockedByShield(source) && getActiveItem().getItem() instanceof ShieldItem;
    }

    @ModifyVariable(method = "applyDamage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;applyArmorToDamage(Lnet/minecraft/entity/damage/DamageSource;F)F"), argsOnly = true)
    private float sandek$applyParryEffect(float amount, @Local(argsOnly = true) DamageSource source) {
        ItemStack stack = getStackInHand(getActiveHand());
        if (isUsingItem() && isPlayer() && !source.isIn(DamageTypeTags.BYPASSES_SHIELD)
//                && !(stack.getItem() instanceof ShieldItem)
        ) {
            Sandek.LOGGER.info("blockedByShield(source) value: {}, getActiveItem(): {}, getActiveItem().getItem() instanceof Parryable parryable: {}",
                    blockedByShield(source), stack, getActiveItem().getItem() instanceof Parryable);
            if (blockedByShield(source) && stack.getItem() instanceof Parryable parryable) {
                return amount * (1 - parryable.getDamageDecreaseRate(source.getAttacker()));
            }
        }
        return amount;
    }

//    @ModifyArg(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;damageShield(F)V"))
//    private float sandek$getDamageAmount(float amount) {
//        if (getStackInHand(getActiveHand()).getItem() instanceof Parryable parryable) {
//            return amount * (1 - parryable.getDamageDecreaseRate((LivingEntity) (Object) this));
//        }
//
//        return amount;
//    }
//
//    @ModifyVariable(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/damage/DamageSource;isIn(Lnet/minecraft/registry/tag/TagKey;)Z", ordinal = 1), ordinal = 2)
//    private float sandek$applyBlocking(float amount, @Local(argsOnly = true) DamageSource source, @Local(name = "f") float originAmount) {
//        if (getStackInHand(getActiveHand()).getItem() instanceof Parryable parryable) {
//            return originAmount * (1 - parryable.getDamageDecreaseRate((LivingEntity) (Object) this));
//        }
//
//        return amount;
//    }
}
