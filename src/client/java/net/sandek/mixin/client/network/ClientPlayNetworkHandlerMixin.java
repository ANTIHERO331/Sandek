package net.sandek.mixin.client.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.sandek.network.payload.s2c.FoodNutritionPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    @Inject(method = "unloadWorld", at = @At("TAIL"))
    private void sandek$unregister(CallbackInfo ci) {
        ClientPlayNetworking.unregisterGlobalReceiver(FoodNutritionPayload.PAYLOAD_ID);
    }
}
