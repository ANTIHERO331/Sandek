package net.sandek.worldgen;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.placementmodifier.*;
import net.sandek.main.Sandek;

import java.util.List;

public class SandekPlacedFeatures {
    public static final RegistryKey<PlacedFeature> ORE_SILVER_SMALL = register("ore_silver_small");
    public static final RegistryKey<PlacedFeature> ORE_SILVER_LARGE = register("ore_silver_large");
    public static final RegistryKey<PlacedFeature> ORE_MITHRIL_SMALL = register("ore_mithril_small");
    public static final RegistryKey<PlacedFeature> ORE_MITHRIL_LARGE = register("ore_mithril_large");

    public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
        RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
        PlacedFeatures.register(featureRegisterable, ORE_SILVER_SMALL, registryEntryLookup.getOrThrow(SandekConfiguredFeatures.ORE_SILVER_SMALL), modifiersWithCount(10, HeightRangePlacementModifier.uniform(YOffset.fixed(-32), YOffset.fixed(63))));
        PlacedFeatures.register(featureRegisterable, ORE_SILVER_LARGE, registryEntryLookup.getOrThrow(SandekConfiguredFeatures.ORE_SILVER_LARGE), modifiersWithCount(5, HeightRangePlacementModifier.uniform(YOffset.fixed(-63), YOffset.fixed(0))));
        PlacedFeatures.register(featureRegisterable, ORE_MITHRIL_SMALL, registryEntryLookup.getOrThrow(SandekConfiguredFeatures.ORE_MITHRIL_SMALL), modifiersWithCount(4, HeightRangePlacementModifier.uniform(YOffset.fixed(-63), YOffset.fixed(-31))));
        PlacedFeatures.register(featureRegisterable, ORE_MITHRIL_LARGE, registryEntryLookup.getOrThrow(SandekConfiguredFeatures.ORE_MITHRIL_LARGE), modifiersWithCount(2, HeightRangePlacementModifier.uniform(YOffset.fixed(-63), YOffset.fixed(-50))));
    }

    private static RegistryKey<PlacedFeature> register(String id) {
        return register(Identifier.of(Sandek.ID, id));
    }

    private static RegistryKey<PlacedFeature> register(Identifier id) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, id);
    }

    private static List<PlacementModifier> modifiers(PlacementModifier countModifier, PlacementModifier heightModifier) {
        return List.of(countModifier, SquarePlacementModifier.of(), heightModifier, BiomePlacementModifier.of());
    }

    private static List<PlacementModifier> modifiersWithCount(int count, PlacementModifier heightModifier) {
        return modifiers(CountPlacementModifier.of(count), heightModifier);
    }

    private static List<PlacementModifier> modifiersWithRarity(int chance, PlacementModifier heightModifier) {
        return modifiers(RarityFilterPlacementModifier.of(chance), heightModifier);
    }
}
