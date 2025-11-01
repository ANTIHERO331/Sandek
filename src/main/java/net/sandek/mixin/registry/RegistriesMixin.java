package net.sandek.mixin.registry;

import net.minecraft.registry.Registries;
import net.sandek.block.SandekFallingBlockManager;
import net.sandek.item.tool.ItemHarvestLevel;
import net.sandek.item.tool.ItemMaxDamage;
import net.sandek.main.init.SandekArmorManager;
import net.sandek.main.init.SandekInteractionRangeManager;
import net.sandek.main.Sandek;
import net.sandek.main.init.VanillaItemDurabilityModifier;
import net.sandek.main.init.VanillaStatusEffectsModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Registries.class)
public abstract class RegistriesMixin {
    @Inject(method = "bootstrap", at = @At(value = "INVOKE", target = "Lnet/minecraft/registry/Registries;freezeRegistries()V"))
    private static void sandek$initCustom(CallbackInfo ci) {
        long cur = System.currentTimeMillis();
        Sandek.LOGGER.info("Initializing Sandek gameplay modification");
        SandekFallingBlockManager.bootstrap();
        SandekInteractionRangeManager.bootstrap();
        SandekArmorManager.bootstrap();
        VanillaStatusEffectsModifier.bootstrap();
        VanillaItemDurabilityModifier.bootstrap();
        ItemHarvestLevel.bootstrap();
        ItemMaxDamage.bootstrap();
        Sandek.LOGGER.info("Sandek gameplay modification initialized in {}ms", System.currentTimeMillis() - cur);
    }
}
