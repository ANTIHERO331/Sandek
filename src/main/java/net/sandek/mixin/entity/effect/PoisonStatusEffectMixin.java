package net.sandek.mixin.entity.effect;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "net.minecraft.entity.effect.PoisonStatusEffect")
public abstract class PoisonStatusEffectMixin {
    @ModifyConstant(method = "canApplyUpdateEffect", constant = @Constant(intValue = 25))
    private int sandek$getDuration(int constant) {
        return 225;
    }
}
