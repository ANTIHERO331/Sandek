package net.sandek.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.gen.GenerationStep;

import static net.fabricmc.fabric.api.biome.v1.BiomeModifications.addFeature;
import static net.sandek.worldgen.SandekPlacedFeatures.*;

public class BiomeFeatureManager {
    public static void init() {}

    static {
        addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_SILVER_SMALL);
        addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_SILVER_LARGE);
        addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_MITHRIL_SMALL);
        addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES, ORE_MITHRIL_LARGE);
    }
}
