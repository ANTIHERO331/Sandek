package net.sandek.mixin.entity.player;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameRules;
import net.sandek.api.HungerAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HungerManager.class)
public abstract class HungerManagerMixin implements HungerAccessor {
    @Shadow
    private int foodLevel;
    @Shadow
    private float saturationLevel;

    @Shadow public abstract void addExhaustion(float exhaustion);

    @Shadow public abstract void setFoodLevel(int foodLevel);

    @Shadow public abstract int getFoodLevel();

    @Unique
    private int sandek$maxHunger = 6;
    @Unique
    private int sandek$healTickTimer = 0;
    @Unique
    private float sandek$maxExhaustion = 1.2f;

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void sandek$onInit(CallbackInfo ci) {
        this.saturationLevel = 6.0f;
    }

    @Redirect(method = "addInternal", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/HungerManager;foodLevel:I", ordinal = 2))
    private int sandek$getMaxSaturationLevel(HungerManager instance) {
        return sandek$maxHunger;
    }

    @Inject(method = "update", at = @At(value = "HEAD"))
    private void sandek$updateMaxHungerManager(PlayerEntity player, CallbackInfo ci) {
        addExhaustion(0.00008f);
        if (player.age % 8000 == 0) setFoodLevel(getFoodLevel() - 1);

        sandek$maxHunger = Math.min(20, 6 + 2 * Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));

        if (foodLevel > sandek$maxHunger) foodLevel = sandek$maxHunger;
        if (saturationLevel > sandek$maxHunger) saturationLevel = sandek$maxHunger;

        boolean naturalRegeneration = player.getWorld().getGameRules().getBoolean(GameRules.NATURAL_REGENERATION);
        sandek$healTickTimer++;
        if (foodLevel <= 0 && saturationLevel <= 0) sandek$healTickTimer = 0;
        if (naturalRegeneration && sandek$healTickTimer >= (player.getPose() == EntityPose.SLEEPING ? 160 : 1280)) {
            player.heal(1.0f);
            sandek$healTickTimer = 0;
        }
    }

    @ModifyVariable(method = "update", at = @At(value = "STORE"), name = "bl")
    private boolean sandek$invalidateCheck(boolean value, @Local(argsOnly = true) PlayerEntity player) {
        return false;
    }

    @ModifyConstant(method = "update", constant = @Constant(intValue = 80, ordinal = 1))
    private int sandek$getStarveCooldown(int constant) {
        return 480;
    }

    @ModifyConstant(method = "update", constant = @Constant(floatValue = 4.0F))
    private float sandek$getUpdateLimit(float constant, @Local(argsOnly = true) PlayerEntity playerEntity) {
        int level = playerEntity.experienceLevel;
        return sandek$maxExhaustion = Math.min(4.0f, 1.2f + 0.4f * Math.max(0, MathHelper.floor(level / 5f)));
    }

    @Inject(method = "readNbt", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/HungerManager;foodLevel:I"))
    private void sandek$readData(NbtCompound nbt, CallbackInfo ci) {
        sandek$maxHunger = nbt.getInt(MAX_HUNGER_KEY);
    }

    @Inject(method = "writeNbt", at = @At(value = "HEAD"))
    private void sandek$saveData(NbtCompound nbt, CallbackInfo ci) {
        nbt.putInt(MAX_HUNGER_KEY, sandek$maxHunger);
    }

    @ModifyReturnValue(method = "isNotFull", at = @At(value = "TAIL"))
    private boolean sandek$isNotFull(boolean original) {
        return this.foodLevel < sandek$maxHunger || this.saturationLevel < sandek$maxExhaustion;
    }

    @ModifyConstant(method = "addExhaustion", constant = @Constant(floatValue = 40.0f))
    private float sandek$getExhaustionLimit(float constant) {
        return 10.0f;
    }

    @Override
    public int getMaxHunger() {
        return sandek$maxHunger;
    }

    @Override
    public int getHealTickTimer() {
        return sandek$healTickTimer;
    }

    @Override
    public void setHealTickTimer(int value) {
        sandek$healTickTimer = value;
    }
}
