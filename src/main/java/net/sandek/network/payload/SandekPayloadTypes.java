package net.sandek.network.payload;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.sandek.network.payload.s2c.*;

public class SandekPayloadTypes {
    public static void init() {}

    static {
        PayloadTypeRegistry.playS2C().register(FurnaceLevelPayload.ID, FurnaceLevelPayload.CODEC);

        PayloadTypeRegistry.playS2C().register(CraftingScreenOpenPayload.ID, CraftingScreenOpenPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingPausedPayload.ID, CraftingPausedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingInterruptedPayload.ID, CraftingInterruptedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingRecipeUpdatePayload.ID, CraftingRecipeUpdatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingStartedPayload.ID, CraftingStartedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingFinishedPayload.ID, CraftingFinishedPayload.CODEC);
    }
}
