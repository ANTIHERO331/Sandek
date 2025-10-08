package net.sandek.mixin.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.entity.mob.EntityStuckable;
import net.sandek.world.SandekGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HostileEntity.class)
public abstract class HostileEntityMixin extends PathAwareEntity implements Monster, EntityStuckable {
    @Unique
    private BlockPos lastBlockPos = getBlockPos();
    @Unique
    private int stuckTimer = 0;

    protected HostileEntityMixin(EntityType<? extends PathAwareEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tickMovement", at = @At("TAIL"))
    private void sandek$updateLastPos(CallbackInfo ci) {
        if (getBlockPos().equals(lastBlockPos)) {
            stuckTimer++;
        } else stuckTimer = 0;

        if (age % 5 == 0) {
            lastBlockPos = getBlockPos();
        }
    }

    @Override
    public boolean isStuck() {
        return getTarget() != null && stuckTimer >= getWorld().getGameRules().getInt(SandekGameRules.HOSTILE_STUCK_TICK);
    }
}
