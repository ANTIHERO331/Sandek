package net.sandek.block;

import net.minecraft.block.*;
import net.minecraft.inventory.Inventory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.sandek.main.Sandek;
import net.sandek.main.registry.InitTimer;
import net.sandek.main.registry.SandekRegistries;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

import static net.minecraft.block.Blocks.*;
import static net.minecraft.registry.tag.BlockTags.*;
import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags.*;

public class BlockHardness {
    private static final List<Block> PORTABLE_BLOCKS = Lists.newArrayList();

    public static float get(Block block, BlockView world) {
        return get(block.getDefaultState(), world);
    }

    public static float get(BlockState state, BlockView world) {
        return get(state, world, BlockPos.ORIGIN);
    }

    public static float get(BlockState state, BlockView world, BlockPos pos) {
        float f = state.getHardness(world, pos);
        if (f == -1) return -1;
        Block block = state.getBlock();
        if (SandekRegistries.isRegistryContainsKey(SandekRegistries.REMAPPED_BLOCK_HARDNESS, block)) {
            f = SandekRegistries.REMAPPED_BLOCK_HARDNESS.get(block);
        }
        if (isPortable(state)) {
            f *= 0.4f;
        }
        return f;
    }

    public static void add(Block block, float hardness) {
        add(block, hardness, false);
    }

    public static void add(Block block, float hardness, boolean portable) {
        if (!Registries.BLOCK.getId(block).getNamespace().equals(Identifier.DEFAULT_NAMESPACE))
            Sandek.LOGGER.info("Attempted to remap hardness for non-vanilla block: {}", block);
        else SandekRegistries.register(SandekRegistries.REMAPPED_BLOCK_HARDNESS, block, hardness, () -> false);
        if (portable) PORTABLE_BLOCKS.add(block);
    }

    public static void add(TagKey<Block> blocks, float hardness) {
        for (RegistryEntry<Block> registryEntry: Registries.BLOCK.iterateEntries(blocks))
            add(registryEntry.value(), hardness);
    }

    public static boolean isPortable(BlockState state) {
        return PORTABLE_BLOCKS.contains(state.getBlock());
    }

    public static void addPortable(TagKey<Block> blocks) {
        for (RegistryEntry<Block> registryEntry: Registries.BLOCK.iterateEntries(blocks))
            addPortable(registryEntry.value());
    }

    public static void addPortable(Block block) {
        PORTABLE_BLOCKS.add(block);
    }

    public static void unload() {
        SandekRegistries.REMAPPED_BLOCK_HARDNESS.clear();
    }

    public static void load(InitTimer timer) {
        add(GRASS_BLOCK, 0.55f);
        add(SHORT_GRASS, 0.02f);
        add(TALL_GRASS, 0.02f);
        add(FERN, 0.02f);
        add(LARGE_FERN, 0.02f);
        add(SEAGRASS, 0.02f);
        add(TALL_SEAGRASS, 0.02f);
        add(TALL_FLOWERS, 0.02f);
        add(DEAD_BUSH, 0.02f);
        add(SWEET_BERRY_BUSH, 0.02f);
        add(CORAL_PLANTS, 0.08f);
        add(SUGAR_CANE, 0.08f);
        add(CLAY, 0.8f);
        add(Blocks.SAND, 0.4f);
        add(RED_SAND, 0.4f);
        add(STONES, 2.4f);
        add(DEEPSLATE, 3.6f);
        add(COBBLESTONE, 2.0f);
        add(DEEPSLATE_COBBLESTONES, 3.0f);
        add(LOGS, 1.2f);
        add(COAL_ORE, 1.2f);
        add(DEEPSLATE_COAL_ORE, 1.8f);
        add(COPPER_ORE, 2.5f);
        add(DEEPSLATE_COPPER_ORE, 3.75f);
        add(GOLD_ORE, 2.4f);
        add(DEEPSLATE_GOLD_ORE, 3.6f);
        add(GLASS_BLOCKS, 2.0f);
        add(COAL_BLOCK, 1.2f);
        add(COPPER_BLOCK, 4.8f);
        add(GOLD_BLOCK, 4.8f);
        add(IRON_BLOCK, 9.6f);
        add(DIAMOND_BLOCK, 19.2f);
        add(EMERALD_BLOCK, 9.6f);
        add(NETHERITE_BLOCK, 153.6f);
        add(RAW_COPPER_BLOCK, 2.4f);
        add(RAW_GOLD_BLOCK, 2.4f);
        add(RAW_IRON_BLOCK, 4.8f);
        add(SPAWNER, 3.0f);
        add(OBSIDIANS, 2.4f);
        add(BASALT, 2.5f);
        add(SMOOTH_BASALT, 2.5f);
        add(NETHERRACK, 0.5f);
        add(CAMPFIRES, 0.6f);
        add(MUD, 0.3f);
        add(REINFORCED_DEEPSLATE, 120.0f);

        Registries.BLOCK.forEach(block -> {
            if (block instanceof CraftingTableBlock) addPortable(block);
            else if (block instanceof AbstractLeveledFurnaceBlock) addPortable(block);
            else if (Registries.BLOCK.getId(block).getPath().contains("polished")) addPortable(block);
            else if (block instanceof ButtonBlock) addPortable(block);
            else if (block instanceof BlockWithEntity e && e instanceof Inventory) addPortable(block);
        });
        addPortable(WOODEN_DOORS);
        addPortable(CAMPFIRES);
        addPortable(MUD_BRICKS);
        addPortable(MUD_BRICK_SLAB);
        addPortable(MUD_BRICK_STAIRS);
        addPortable(MUD_BRICK_WALL);


        timer.onInitFinish();
    }
}
