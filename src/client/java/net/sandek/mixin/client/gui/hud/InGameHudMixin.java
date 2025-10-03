package net.sandek.mixin.client.gui.hud;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @ModifyConstant(method = "renderFood", constant = @Constant(intValue = 10))
    private int sandek$getMaxHunger(int constant, @Local(argsOnly = true) PlayerEntity player) {
        return Math.min(10, 3 + Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));
    }
}
