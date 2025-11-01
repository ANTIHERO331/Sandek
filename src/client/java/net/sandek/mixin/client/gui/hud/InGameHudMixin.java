package net.sandek.mixin.client.gui.hud;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Unique
    private int sandek$cachedExpLevel = -1;
    @Unique
    private int sandek$cachedHungerCount = -1;

    @ModifyConstant(method = "renderFood", constant = @Constant(intValue = 10))
    private int sandek$getMaxHunger(int constant, @Local(argsOnly = true) PlayerEntity player) {
        if (sandek$cachedExpLevel == -1 || sandek$cachedExpLevel != player.experienceLevel) {
            sandek$cachedExpLevel = player.experienceLevel;
            sandek$cachedHungerCount = Math.min(10, 6 - player.getWorld().getLevelProperties().getDifficulty().getId() + Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));
        }
        return sandek$cachedHungerCount;
    }

    @Redirect(method = "renderArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getArmor()I"))
    private static int sandek$getAttributeArmor(PlayerEntity instance) {
        return (int) Math.round(instance.getAttributeValue(EntityAttributes.GENERIC_ARMOR));
    }
}
