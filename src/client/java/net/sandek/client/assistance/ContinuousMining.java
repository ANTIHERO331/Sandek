package net.sandek.client.assistance;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.world.World;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

import static net.minecraft.block.Blocks.*;

public class ContinuousMining {
    private static final List<List<Block>> PREDICATES = Lists.newArrayList();
    private static boolean initialized = false;

    public static boolean match(BlockState rule, BlockState target) {
        return PREDICATES.stream().anyMatch(blocks -> blocks.contains(rule.getBlock()) && blocks.contains(target.getBlock()));
    }

    public static boolean isTargetBlockMatching(World world, BlockState rule, BlockState target) {
        if (world == null) throw new UnsupportedOperationException("Matching check can only used in world");

        return target.isOf(rule.getBlock()) || match(rule, target);
    }

    public static void init() {
        if (initialized) return;
        initialized = true;
        PREDICATES.add(List.of(
                DIRT,
                COARSE_DIRT,
                ROOTED_DIRT,
                GRASS_BLOCK,
                MYCELIUM,
                PODZOL,
                DIRT_PATH,
                FARMLAND
                )
        );
        PREDICATES.add(List.of(
                SHORT_GRASS,
                TALL_GRASS,
                FERN,
                LARGE_FERN
                )
        );
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.PLANKS)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.FLOWERS)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.ICE)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.BANNERS)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.BEDS)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.FENCE_GATES)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.WOODEN_FENCES)));
        PREDICATES.add(flat((RegistryEntryList<Block>) Registries.BLOCK.iterateEntries(BlockTags.WALLS)));
    }

    private static List<Block> flat(RegistryEntryList<Block> blockEntries) {
        return blockEntries.stream().map(RegistryEntry::value).toList();
    }
}
