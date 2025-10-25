package net.sandek.mixin.client.gui.screen.option;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.Difficulty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(OptionsScreen.class)
public abstract class OptionsScreenMixin extends Screen {
    protected OptionsScreenMixin(Text title) {
        super(title);
    }

    @Redirect(method = "createTopRightButton", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/world/ClientWorld$Properties;isHardcore()Z"))
    private boolean sandek$extraConfirm(ClientWorld.Properties instance) {
        return !instance.isHardcore() && (client.getServer() == null || !client.getServer().getSaveProperties().areCommandsAllowed());
    }

    @ModifyReturnValue(method = "createDifficultyButtonWidget", at = @At("TAIL"))
    private static CyclingButtonWidget<Difficulty> sandek$disableDifficulty(CyclingButtonWidget<Difficulty> original, @Local(argsOnly = true) MinecraftClient client) {
        if (original.active && client.world != null && client.getServer() != null && !client.getServer().getSaveProperties().areCommandsAllowed())
            original.active = false;

        MutableText mutableText = Text.literal("");
        if (original.active) {
            mutableText.append(Text.translatable("difficulty.enabled.desc.1").formatted(Formatting.GREEN)).append(ScreenTexts.LINE_BREAK)
                    .append(Text.translatable("difficulty.enabled.desc.2").formatted(Formatting.DARK_GRAY));

            original.setTooltip(Tooltip.of(mutableText));
        } else {
            mutableText.append(Text.translatable("difficulty.disabled.desc.1").formatted(Formatting.RED)).append(ScreenTexts.LINE_BREAK)
                    .append(Text.translatable("difficulty.disabled.desc.2").formatted(Formatting.DARK_GRAY));

            original.setTooltip(Tooltip.of(mutableText));
        }
        return original;
    }
}
