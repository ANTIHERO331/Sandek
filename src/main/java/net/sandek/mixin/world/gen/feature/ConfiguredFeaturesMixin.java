package net.sandek.mixin.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.sandek.worldgen.SandekConfiguredFeatures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConfiguredFeatures.class)
public abstract class ConfiguredFeaturesMixin {
    @Inject(method = "bootstrap", at = @At(value = "TAIL"))
    private static void sandek$bootOther(Registerable<ConfiguredFeature<?, ?>> featureRegisterable, CallbackInfo ci) {
        SandekConfiguredFeatures.bootstrap(featureRegisterable);
    }
}
