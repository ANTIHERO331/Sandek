package net.sandek.main;

import net.fabricmc.api.ModInitializer;
import net.sandek.block.SandekBlocks;
import net.sandek.block.SandekReplaceableBlocks;
import net.sandek.block.entity.SandekBlockEntityTypes;
import net.sandek.component.type.SandekFoodComponents;
import net.sandek.entity.SandekEntityTypes;
import net.sandek.entity.ai.brain.SandekMemoryModuleTypes;
import net.sandek.entity.player.SandekNutritionManager;
import net.sandek.item.SandekItemGroupManager;
import net.sandek.item.SandekItems;
import net.sandek.item.food.VanillaFoodItems;
import net.sandek.item.tool.ExtraToolMaterials;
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
        ExtraToolMaterials.HarvestLevels.init();
        ExtraToolMaterials.VanillaDurabilityModify.init();
        SandekReplaceableBlocks.init();
        VanillaFoodItems.init();

        SandekBlockTags.init();
        SandekItemTags.init();

        SandekBlocks.init();
        SandekItems.init();
        SandekEntityTypes.init();
        SandekGameRules.init();
        SandekNutritionManager.bootstrap();

        SandekItemGroupManager.init();
        SandekScreenHandlerTypes.init();
        SandekBlockEntityTypes.init();
        SandekFoodComponents.init();
        SandekMemoryModuleTypes.init();
        BiomeFeatureManager.init();

        SandekEventHandler.init();
        SandekPayloadTypes.init();
    }
}
