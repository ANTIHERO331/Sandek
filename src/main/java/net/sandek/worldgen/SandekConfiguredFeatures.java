package net.sandek.worldgen;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.sandek.block.SandekBlocks;
import net.sandek.main.Sandek;

import java.util.List;

public class SandekConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?,?>> ORE_SILVER_SMALL = of("ore_silver_small");
    public static final RegistryKey<ConfiguredFeature<?,?>> ORE_SILVER_LARGE = of("ore_silver_large");
    public static final RegistryKey<ConfiguredFeature<?,?>> ORE_MITHRIL_SMALL = of("ore_mithril_small");
    public static final RegistryKey<ConfiguredFeature<?,?>> ORE_MITHRIL_LARGE = of("ore_mithril_large");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
        RuleTest ruleTest2 = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest ruleTest3 = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        List<OreFeatureConfig.Target> list = List.of(
                OreFeatureConfig.createTarget(ruleTest2, SandekBlocks.SILVER_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(ruleTest3, SandekBlocks.DEEPSLATE_SILVER_ORE.getDefaultState())
        );
        List<OreFeatureConfig.Target> list2 = List.of(
                OreFeatureConfig.createTarget(ruleTest2, SandekBlocks.MITHRIL_ORE.getDefaultState()),
                OreFeatureConfig.createTarget(ruleTest3, SandekBlocks.DEEPSLATE_MITHRIL_ORE.getDefaultState())
        );
        ConfiguredFeatures.register(featureRegisterable, ORE_SILVER_SMALL, Feature.ORE, new OreFeatureConfig(list, 6));
        ConfiguredFeatures.register(featureRegisterable, ORE_SILVER_LARGE, Feature.ORE, new OreFeatureConfig(list, 12));
        ConfiguredFeatures.register(featureRegisterable, ORE_MITHRIL_SMALL, Feature.ORE, new OreFeatureConfig(list2, 4));
        ConfiguredFeatures.register(featureRegisterable, ORE_MITHRIL_LARGE, Feature.ORE, new OreFeatureConfig(list2, 8));
    }

    private static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Sandek.ID, id));
    }
}
