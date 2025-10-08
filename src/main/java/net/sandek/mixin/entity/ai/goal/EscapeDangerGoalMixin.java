package net.sandek.mixin.entity.ai.goal;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import net.sandek.entity.Panickable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EscapeDangerGoal.class)
public abstract class EscapeDangerGoalMixin extends Goal {
    @Shadow @Final protected PathAwareEntity mob;

    @Unique
    private Path sandek$fleePath = null;

    @ModifyReturnValue(method = "isInDanger", at = @At("TAIL"))
    private boolean sandek$canFlee(boolean original) {
        return (mob instanceof Panickable panickable && panickable.getPanicFlag());
    }

    @Redirect(method = "canStart", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/ai/goal/EscapeDangerGoal;findTarget()Z"))
    private boolean sandek$refind(EscapeDangerGoal instance) {
        DamageSource damageSource = this.mob.getRecentDamageSource();
        if (damageSource == null || damageSource.getPosition() == null) {
            return false;
        }

        boolean useAttackerPos = damageSource.getAttacker() != null;
        Vec3d damageSourcePos = useAttackerPos ? damageSource.getAttacker().getPos() : damageSource.getPosition();

        Vec3d safePos = NoPenaltyTargeting.findFrom(this.mob, 16, 7, damageSourcePos);
        if (safePos == null) {
            return false;
        } else if (damageSourcePos.squaredDistanceTo(safePos.x, safePos.y, safePos.z) < damageSourcePos.squaredDistanceTo(this.mob.getPos())) {
            return false;
        } else {
            this.sandek$fleePath = this.mob.getNavigation().findPathTo(safePos.x, safePos.y, safePos.z, 0);
            return this.sandek$fleePath != null;
        }
    }

    @Redirect(method = "start", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/ai/pathing/EntityNavigation;startMovingTo(DDDD)Z"))
    private boolean sandek$moveAlongPath(EntityNavigation instance, double x, double y, double z, double speed) {
        return instance.startMovingAlong(sandek$fleePath, speed);
    }
}
