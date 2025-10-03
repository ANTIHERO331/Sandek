package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.MatchToolLootCondition;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.condition.TableBonusLootCondition;
import net.minecraft.loot.entry.AlternativeEntry;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.sandek.block.*;
import net.sandek.item.SandekItems;

import java.util.concurrent.CompletableFuture;

import static net.sandek.block.SandekBlocks.*;

public class SandekBlockLootTableGen extends FabricBlockLootTableProvider {
    protected SandekBlockLootTableGen(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        Registries.BLOCK.forEach(block -> {
            switch (block) {
                case CraftingTableBlock craftingTableBlock -> addDrop(block);
                case AbstractLeveledFurnaceBlock furnaceBlock -> addDrop(block);
                default -> {}
            }
        });
        addDrop(SILVER_BLOCK);
        addDrop(STEEL_BLOCK);
        addDrop(MITHRIL_BLOCK);
        addDrop(RAW_SILVER_BLOCK);
        addDrop(RAW_MITHRIL_BLOCK);
        addDrop(SILVER_ORE, block -> oreDrops(block, SandekItems.RAW_SILVER));
        addDrop(DEEPSLATE_SILVER_ORE, block -> oreDrops(block, SandekItems.RAW_SILVER));
        addDrop(MITHRIL_ORE, block -> oreDrops(block, SandekItems.RAW_MITHRIL));
        addDrop(DEEPSLATE_MITHRIL_ORE, block -> oreDrops(block, SandekItems.RAW_MITHRIL));
        addDrop(Blocks.GRAVEL, LootTable
                .builder()
                .pool(LootPool
                        .builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(AlternativeEntry.builder(
                                ItemEntry
                                        .builder(Items.GRAVEL)
                                        .conditionally(createSilkTouchCondition()),
                                ItemEntry
                                        .builder(SandekItems.FLINT_SHARD)
                                        .conditionally(RandomChanceLootCondition.builder(5f / 32f)),
                                ItemEntry
                                        .builder(SandekItems.COPPER_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f)),
                                ItemEntry
                                        .builder(SandekItems.SILVER_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f)),
                                ItemEntry
                                        .builder(Items.FLINT)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 32f / 3f)),
                                ItemEntry
                                        .builder(Items.IRON_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f)),
                                ItemEntry
                                        .builder(Items.GOLD_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f)),
                                ItemEntry
                                        .builder(SandekItems.OBSIDIAN_SHARD)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f / 3f)),
                                ItemEntry
                                        .builder(SandekItems.EMERALD_SHARD)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f / 3f / 3f)),
                                ItemEntry
                                        .builder(SandekItems.DIAMOND_SHARD)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f / 3f / 3f / 3f)),
                                ItemEntry
                                        .builder(SandekItems.MITHRIL_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f / 3f / 3f / 3f / 3f)),
                                ItemEntry
                                        .builder(SandekItems.NETHERITE_NUGGET)
                                        .conditionally(RandomChanceLootCondition.builder(1 / 18f / 3f / 3f / 3f / 3f / 3f / 3f / 3f)),
                                ItemEntry
                                        .builder(Items.GRAVEL)
                                )
                        ).build()
                )
        );

        addLogDrop(Blocks.OAK_LOG);
        addLogDrop(Blocks.SPRUCE_LOG);
        addLogDrop(Blocks.BIRCH_LOG);
        addLogDrop(Blocks.JUNGLE_LOG);
        addLogDrop(Blocks.ACACIA_LOG);
        addLogDrop(Blocks.DARK_OAK_LOG);
        addLogDrop(Blocks.CHERRY_LOG);
        addLogDrop(Blocks.WARPED_STEM);
        addLogDrop(Blocks.CRIMSON_STEM);
        addLogDrop(Blocks.STRIPPED_OAK_LOG);
        addLogDrop(Blocks.STRIPPED_SPRUCE_LOG);
        addLogDrop(Blocks.STRIPPED_BIRCH_LOG);
        addLogDrop(Blocks.STRIPPED_JUNGLE_LOG);
        addLogDrop(Blocks.STRIPPED_ACACIA_LOG);
        addLogDrop(Blocks.STRIPPED_DARK_OAK_LOG);
        addLogDrop(Blocks.STRIPPED_MANGROVE_LOG);
        addLogDrop(Blocks.STRIPPED_CHERRY_LOG);
        addLogDrop(Blocks.STRIPPED_WARPED_STEM);
        addLogDrop(Blocks.STRIPPED_CRIMSON_STEM);
        addLogDrop(Blocks.OAK_WOOD);
        addLogDrop(Blocks.SPRUCE_WOOD);
        addLogDrop(Blocks.BIRCH_WOOD);
        addLogDrop(Blocks.JUNGLE_WOOD);
        addLogDrop(Blocks.ACACIA_WOOD);
        addLogDrop(Blocks.DARK_OAK_WOOD);
        addLogDrop(Blocks.MANGROVE_WOOD);
        addLogDrop(Blocks.CHERRY_WOOD);
        addLogDrop(Blocks.WARPED_HYPHAE);
        addLogDrop(Blocks.CRIMSON_HYPHAE);
        addLogDrop(Blocks.STRIPPED_OAK_WOOD);
        addLogDrop(Blocks.STRIPPED_SPRUCE_WOOD);
        addLogDrop(Blocks.STRIPPED_BIRCH_WOOD);
        addLogDrop(Blocks.STRIPPED_JUNGLE_WOOD);
        addLogDrop(Blocks.STRIPPED_ACACIA_WOOD);
        addLogDrop(Blocks.STRIPPED_DARK_OAK_WOOD);
        addLogDrop(Blocks.STRIPPED_MANGROVE_WOOD);
        addLogDrop(Blocks.STRIPPED_CHERRY_WOOD);
        addLogDrop(Blocks.STRIPPED_CRIMSON_HYPHAE);
        addLogDrop(Blocks.STRIPPED_WARPED_HYPHAE);
    }

    public void addLogDrop(Block block) {
        addDrop(block, LootTable
                .builder()
                .pool(LootPool
                        .builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(AlternativeEntry
                                .builder(ItemEntry.builder(block)
                                                .conditionally(MatchToolLootCondition.builder(ItemPredicate.Builder.create().tag(ItemTags.AXES))),
                                        ItemEntry.builder(Items.STICK)
                                                .conditionally(SurvivesExplosionLootCondition.builder())
                                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 8.0f)))
                        ))
                )
        );
    }

    @Override
    public LootTable.Builder leavesDrops(Block leaves, Block sapling, float... saplingChance) {
        RegistryWrapper.Impl<Enchantment> enchantments = registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        float maxDropChance = 0.05f;
        return dropsWithSilkTouchOrShears(leaves, addSurvivesExplosionCondition(leaves, ItemEntry.builder(sapling))
                        .conditionally(TableBonusLootCondition.builder(enchantments.getOrThrow(Enchantments.FORTUNE), saplingChance))
                ).pool(
                        LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(1.0F))
                                .conditionally(createWithoutShearsOrSilkTouchCondition())
                                .with(applyExplosionDecay(leaves, ItemEntry.builder(Items.STICK).apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                        ).conditionally(TableBonusLootCondition.builder(enchantments.getOrThrow(Enchantments.FORTUNE),
                                        maxDropChance / 10, maxDropChance / 9, maxDropChance / 8, maxDropChance / 6, maxDropChance))
                                )
                );
    }
}
