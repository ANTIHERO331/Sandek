package net.sandek.mixin.world.gen.feature;

import net.minecraft.registry.Registerable;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.sandek.worldgen.SandekPlacedFeatures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlacedFeatures.class)
public abstract class PlacedFeaturesMixin {
    @Inject(method = "bootstrap", at = @At(value = "TAIL"))
    private static void sandek$bootOther(Registerable<PlacedFeature> featureRegisterable, CallbackInfo ci) {
        SandekPlacedFeatures.bootstrap(featureRegisterable);
    }
}
