package net.sandek.mixin.entity.player;

import net.minecraft.entity.player.HungerConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(HungerConstants.class)
public abstract class HungerConstantsMixin {
    @ModifyVariable(method = "calculateSaturation", at = @At("HEAD"), argsOnly = true)
    private static int sandek$calculateNew(int value) {
        return Math.max(1, value);
    }
}
