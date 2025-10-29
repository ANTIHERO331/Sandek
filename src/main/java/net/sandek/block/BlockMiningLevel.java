package net.sandek.block;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.sandek.api.EffectiveBlocksAccessor;
import net.sandek.item.tool.ItemHarvestLevel;

import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags.*;
import static net.minecraft.block.Blocks.*;
import static net.minecraft.registry.tag.BlockTags.*;
import static net.sandek.block.SandekBlocks.*;

public class BlockMiningLevel {
    private static final Object2IntMap<Block> REQUIRED_LEVEL = new Object2IntOpenHashMap<>();

    public static boolean canMine(ItemStack stack, BlockState state) {
        int i = query(state.getBlock());
        int j = 0;
        if (state.isIn(((EffectiveBlocksAccessor) stack.getItem()).sandek$getEffectiveBlocks())) {
            j = ItemHarvestLevel.query(stack);
        }

        if (stack.isEmpty()) return i <= 0;
        else return i <= j;
    }

    public static int query(Block block) {
        return REQUIRED_LEVEL.getOrDefault(block, 0);
    }

    private static void put(Block block, int level) {
        REQUIRED_LEVEL.put(block, level);
    }

    private static void put(TagKey<Block> blocks, int level) {
        for (RegistryEntry<Block> registryEntry :Registries.BLOCK.iterateEntries(blocks))
            put(registryEntry.value(), level);
    }

    public static void unload() {
        REQUIRED_LEVEL.clear();
    }

    public static void load() {
        put(LOGS, 1);
        put(STONE_ORE_REPLACEABLES, 1);
        put(DEEPSLATE_ORE_REPLACEABLES, 2);
        put(COAL_ORE, 1);
        put(COPPER_ORE, 1);
        put(SILVER_ORE, 1);
        put(GOLD_ORE, 1);
        put(IRON_ORE, 2);
        put(MITHRIL_ORE, 4);
        put(DEEPSLATE_COAL_ORE, 2);
        put(DEEPSLATE_COPPER_ORE, 3);
        put(DEEPSLATE_SILVER_ORE, 3);
        put(DEEPSLATE_GOLD_ORE, 3);
        put(DEEPSLATE_IRON_ORE, 4);
        put(DEEPSLATE_MITHRIL_ORE, 5);

        put(COPPER_BLOCK, 3);
        put(GOLD_BLOCK, 3);
        put(OBSIDIANS, 3);
        put(IRON_BLOCK, 4);
        put(STEEL_BLOCK, 5);
        put(DIAMOND_BLOCK, 6);
        put(NETHERITE_BLOCK, 7);
        put(BlockTags.ICE, 1);
        put(GLASS_BLOCKS, 1);
        put(COBBLESTONES, 1);
        put(DEEPSLATE_COBBLESTONES, 1);

        put(COMMAND_BLOCK, Byte.MAX_VALUE);
        put(CHAIN_COMMAND_BLOCK, Byte.MAX_VALUE);
        put(REPEATING_COMMAND_BLOCK, Byte.MAX_VALUE);
        put(BEDROCK, Byte.MAX_VALUE);
        put(STRUCTURE_BLOCK, Byte.MAX_VALUE);
        put(STRUCTURE_VOID, Byte.MAX_VALUE);
        put(BARRIER, Byte.MAX_VALUE);
        put(LIGHT, Byte.MAX_VALUE);
    }
}
