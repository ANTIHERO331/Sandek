package net.sandek.block;

import net.minecraft.block.Block;
import net.minecraft.item.ToolItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.sandek.item.tool.ExtraToolMaterials;
import net.sandek.main.registry.SandekRegistries;

import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags.*;
import static net.minecraft.block.Blocks.*;
import static net.minecraft.registry.tag.BlockTags.*;
import static net.sandek.block.SandekBlocks.*;

public class BlockHarvestLevels {
    public static int get(Block block) {
        return SandekRegistries.REQUIRED_LEVEL.getOrDefault(block, 0);
    }

    public static boolean canMine(ToolItem item, Block harvestTarget) {
        return get(harvestTarget) <= ExtraToolMaterials.HarvestLevels.get(item.getMaterial());
    }

    public static boolean canBareMine(Block harvestTarget) {
        return get(harvestTarget) <= 0;
    }

    private static void add(int level, Block block) {
        SandekRegistries.register(SandekRegistries.REQUIRED_LEVEL, block, level);
    }

    private static void add(int level, Block block, Block... blocks) {
        add(level, block);
        for (Block entry : blocks) add(level, entry);
    }

    private static void add(int level, TagKey<Block> blocks) {
        for (RegistryEntry<Block> registryEntry :Registries.BLOCK.iterateEntries(blocks))
            add(level, registryEntry.value());
    }

    public static void unload() {
        SandekRegistries.REQUIRED_LEVEL.clear();
    }

    public static void load() {
        add(1, LOGS);
        add(1, STONE_ORE_REPLACEABLES);
        add(2, DEEPSLATE_ORE_REPLACEABLES);
        add(1, COAL_ORE);
        add(1, COPPER_ORE);
        add(1, SILVER_ORE);
        add(1, GOLD_ORE);
        add(2, IRON_ORE);
        add(4, MITHRIL_ORE);
        add(2, DEEPSLATE_COAL_ORE);
        add(3, DEEPSLATE_COPPER_ORE);
        add(3, DEEPSLATE_SILVER_ORE);
        add(3, DEEPSLATE_GOLD_ORE);
        add(4, DEEPSLATE_IRON_ORE);
        add(5, DEEPSLATE_MITHRIL_ORE);

        add(3, COPPER_BLOCK);
        add(3, GOLD_BLOCK);
        add(3, OBSIDIANS);
        add(4, IRON_BLOCK);
        add(5, STEEL_BLOCK);
        add(6, DIAMOND_BLOCK);
        add(7, NETHERITE_BLOCK);
        add(1, BlockTags.ICE);
        add(1, GLASS_BLOCKS);
        add(1, COBBLESTONES);
        add(1, DEEPSLATE_COBBLESTONES);

        add(Integer.MAX_VALUE, COMMAND_BLOCK);
        add(Integer.MAX_VALUE, CHAIN_COMMAND_BLOCK);
        add(Integer.MAX_VALUE, REPEATING_COMMAND_BLOCK);
        add(Integer.MAX_VALUE, BEDROCK);
        add(Integer.MAX_VALUE, STRUCTURE_BLOCK);
        add(Integer.MAX_VALUE, STRUCTURE_VOID);
        add(Integer.MAX_VALUE, BARRIER);
        add(Integer.MAX_VALUE, LIGHT);
    }
}
