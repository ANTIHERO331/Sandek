package net.sandek.network.payload;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.entity.player.SandekNutritionManager;
import net.sandek.network.payload.c2s.NutritionTooltipNotifierPayload;
import net.sandek.network.payload.s2c.*;

public class SandekPayloadTypes {
    public static void init() {}

    private static void initServerReceiver() {
        ServerPlayNetworking.registerGlobalReceiver(NutritionTooltipNotifierPayload.ID, (payload, context) -> {
            PlayerDataAccessor player = (PlayerDataAccessor) context.player();
            SandekNutritionManager nutritionManager = player.getNutritionManager();
            ServerPlayNetworking.send(context.player(), new FoodNutritionPayload(
                    nutritionManager.getWater(),
                    nutritionManager.getVitamin(),
                    nutritionManager.getCellulose(),
                    nutritionManager.getProtein(),
                    nutritionManager.getGlycemia()
                    )
            );
        });
    }

    private static void registerS2C() {
        PayloadTypeRegistry.playS2C().register(FurnaceLevelPayload.ID, FurnaceLevelPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingScreenOpenPayload.ID, CraftingScreenOpenPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingPausedPayload.ID, CraftingPausedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingInterruptedPayload.ID, CraftingInterruptedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingRecipeUpdatePayload.ID, CraftingRecipeUpdatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingStartedPayload.ID, CraftingStartedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CraftingFinishedPayload.ID, CraftingFinishedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(FoodNutritionPayload.ID, FoodNutritionPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(PlayerPropertyUpdatePayload.ID, PlayerPropertyUpdatePayload.CODEC);
    }

    private static void registerC2S() {
        PayloadTypeRegistry.playC2S().register(NutritionTooltipNotifierPayload.ID, NutritionTooltipNotifierPayload.CODEC);
    }

    static {
        registerS2C();
        registerC2S();
        initServerReceiver();
    }
}
