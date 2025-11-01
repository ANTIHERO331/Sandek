package net.sandek.mixin.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Attackable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.component.NutritionComponent;
import net.sandek.component.SandekComponentTypes;
import net.sandek.entity.player.NutritionManager;
import net.sandek.item.Parryable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements Attackable {
    @Shadow public abstract ItemStack getStackInHand(Hand hand);

    @Shadow public abstract boolean isBlocking();

    @Shadow
    public abstract Hand getActiveHand();

    @Shadow
    protected ItemStack activeItemStack;
    @Unique
    private float damageBlocked = -1;

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @ModifyConstant(method = "damage", slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;damageShield(F)V")), constant = @Constant(floatValue = 0.0F, ordinal = 0))
    private float sandek$getRemainingAmount(float constant, @Local(argsOnly = true) DamageSource source, @Local(argsOnly = true) float amount) {
        ItemStack stack = getStackInHand(getActiveHand());
        if (stack.getItem() instanceof Parryable parryable) {
            return amount - (damageBlocked = MathHelper.ceil(amount * parryable.getDamageDecreaseRate(source.getAttacker())));
        } else {
            return amount * 0.5f; // Reduces half damage by default
        }
    }

    @ModifyArg(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerEntity;increaseStat(Lnet/minecraft/util/Identifier;I)V"), index = 1)
    private int sandek$getAmount(int par2) {
        float t = damageBlocked;
        damageBlocked = -1;
        return Math.round(t * 10.0F);
    }

    @ModifyConstant(method = "isBlocking", constant = @Constant(intValue = 5))
    private int sandek$getBlockingDelay(int constant, @Local Item item) {
        return item instanceof Parryable parryable ? parryable.getBlockingDelay(this.activeItemStack) : 5;
    }

    @Redirect(method = "handleStatus", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;playSound(Lnet/minecraft/sound/SoundEvent;FF)V", ordinal = 2))
    private void sandek$getBlockingSound(LivingEntity instance, SoundEvent soundEvent, float v, float p) {
        SoundEvent event = this.activeItemStack.getItem() instanceof Parryable parryable ? parryable.getBlockingSound() : null;
        if (event != null) {
            instance.playSound(event, v, p);
        }
    }

    @Inject(method = "consumeItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;finishUsing(Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/item/ItemStack;"))
    private void sandek$replenishNutrition(CallbackInfo ci) {
        NutritionComponent component = this.activeItemStack.get(SandekComponentTypes.NUTRITION);
        if (component != null) {
            LivingEntity livingEntity = (LivingEntity) (Object) this;
            if (livingEntity instanceof PlayerEntity player) {
                NutritionManager nutritionManager = ((PlayerDataAccessor) player).getNutritionManager();
                nutritionManager.replenish(component);
            }
        }
    }
}
