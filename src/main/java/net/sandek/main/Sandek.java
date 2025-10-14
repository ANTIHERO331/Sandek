package net.sandek.main;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.sandek.block.SandekBlocks;
import net.sandek.block.SandekReplaceableBlocks;
import net.sandek.block.entity.SandekBlockEntityTypes;
import net.sandek.component.SandekComponentTypes;
import net.sandek.component.type.SandekNutritionComponents;
import net.sandek.component.type.VanillaFoodNutritions;
import net.sandek.component.type.SandekFoodComponents;
import net.sandek.entity.SandekEntityTypes;
import net.sandek.entity.ai.brain.SandekMemoryModuleTypes;
import net.sandek.entity.effect.SandekStatusEffects;
import net.sandek.item.SandekItemGroupManager;
import net.sandek.item.SandekItems;
import net.sandek.item.food.VanillaFoodItems;
import net.sandek.item.tool.ExtraToolMaterials;
import net.sandek.main.config.SandekConfig;
import net.sandek.main.debug.DebuggingContext;
import net.sandek.main.registry.SandekEventHandler;
import net.sandek.network.payload.SandekPayloadTypes;
import net.sandek.screen.SandekScreenHandlerTypes;
import net.sandek.tags.SandekBlockTags;
import net.sandek.tags.SandekItemTags;
import net.sandek.world.SandekGameRules;
import net.sandek.worldgen.BiomeFeatureManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Sandek implements ModInitializer {
    public static final String ID = "sandek";
    public static final Logger LOGGER = LoggerFactory.getLogger(Sandek.class);

    @Override
    public void onInitialize() {
        SandekConfig.load();

        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            DebuggingContext.init();
        }

        ExtraToolMaterials.HarvestLevels.init();
        ExtraToolMaterials.VanillaDurabilityModify.init();
        SandekReplaceableBlocks.init();
        SandekFoodComponents.init();
        SandekNutritionComponents.init();
        VanillaFoodItems.init();
        VanillaFoodNutritions.init();
        SandekComponentTypes.init();
        SandekStatusEffects.init();

        SandekBlockTags.init();
        SandekItemTags.init();

        SandekBlocks.init();
        SandekItems.init();
        SandekEntityTypes.init();
        SandekGameRules.init();

        SandekItemGroupManager.init();
        SandekScreenHandlerTypes.init();
        SandekBlockEntityTypes.init();
        SandekMemoryModuleTypes.init();
        BiomeFeatureManager.init();

        SandekEventHandler.init();
        SandekPayloadTypes.init();
    }
}
