package net.sandek.mixin.entity.ai.goal;

import net.minecraft.entity.ai.goal.BowAttackGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(BowAttackGoal.class)
public abstract class BowAttackGoalMixin {
    @ModifyConstant(method = "tick", slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/HostileEntity;isUsingItem()Z")), constant = @Constant(intValue = 20))
    private int sandek$getUsingCooldown(int constant) {
        return 40;
    }
}
