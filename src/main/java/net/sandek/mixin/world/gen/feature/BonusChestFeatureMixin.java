package net.sandek.mixin.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.gen.feature.BonusChestFeature;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BonusChestFeature.class)
public abstract class BonusChestFeatureMixin extends Feature<DefaultFeatureConfig> {
    public BonusChestFeatureMixin(Codec<DefaultFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Inject(method = "generate", at = @At(value = "FIELD", target = "Lnet/minecraft/block/Blocks;TORCH:Lnet/minecraft/block/Block;"), cancellable = true)
    private void sandek$cancelTorchGen(FeatureContext<DefaultFeatureConfig> context, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
