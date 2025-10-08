package net.sandek.mixin.entity.player;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Attackable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements Attackable {
    @Shadow public abstract ItemStack getStackInHand(Hand hand);

    @Shadow public abstract ItemStack getActiveItem();

    @Shadow public abstract boolean isBlocking();

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Redirect(method = "damage", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/LivingEntity;hurtTime:I", opcode = Opcodes.PUTFIELD))
    private void sandek$checkDamageAmount(LivingEntity instance, int value, @Local(argsOnly = true) float amount) {
        if (amount < 0.01f) instance.maxHurtTime = 0;
        else instance.maxHurtTime = 10;
        instance.hurtTime = instance.maxHurtTime;
    }

    @Redirect(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;blockedByShield(Lnet/minecraft/entity/damage/DamageSource;)Z"))
    private boolean sande$checkSpecific(LivingEntity instance, DamageSource source) {
        return instance.blockedByShield(source) && getActiveItem().getItem() instanceof ShieldItem;
    }

    @Redirect(method = "getArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;floor(D)I"))
    private int sandek$cast(double value) {
        return (int) value;
    }
}
