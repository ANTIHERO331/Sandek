package net.sandek.mixin.entity.passive;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.world.World;
import net.sandek.entity.Panickable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnimalEntity.class)
public abstract class AnimalEntityMixin extends PassiveEntity implements Panickable {
    @Unique
    private boolean panicking = false;
    @Unique
    private int panickingTicks = 0;
    @Unique
    private int maxPanickingTicks = -1;

    protected AnimalEntityMixin(EntityType<? extends PassiveEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tickMovement", at = @At("TAIL"))
    private void sandek$tickPanic(CallbackInfo ci) {
        if (panicking && maxPanickingTicks != -1) {
            panickingTicks++;
            if (panickingTicks > getMaxPanickingTicks()) {
                panickingTicks = 0;
                panicking = false;
                maxPanickingTicks = -1;
            }
        }
    }

    @Inject(method = "applyDamage", at = @At("HEAD"))
    private void sandek$setPanic(DamageSource source, float amount, CallbackInfo ci) {
        panicking = true;
        maxPanickingTicks = 200;
        getWorld().getOtherEntities(this, getBoundingBox().expand(10, 5, 10), entity -> entity instanceof Panickable)
                .forEach(entity -> {
                    Panickable panickable = ((Panickable) entity);
                    panickable.setPanicking(true);
                    panickable.setMaxPanickingTicks(160);
                });
    }

    @ModifyReturnValue(method = "getXpToDrop", at = @At("TAIL"))
    private int sandek$getXpToDrop(int original) {
        return 0;
    }

    @Override
    public boolean getPanicFlag() {
        return panicking;
    }

    @Override
    public boolean isPanicking() {
        return panicking;
    }

    @Override
    public void setPanicking(boolean panicking) {
        this.panicking = panicking;
    }

    @Override
    public int getMaxPanickingTicks() {
        return maxPanickingTicks;
    }

    @Override
    public void setMaxPanickingTicks(int maxPanickingTicks) {
        this.maxPanickingTicks = maxPanickingTicks;
    }
}
