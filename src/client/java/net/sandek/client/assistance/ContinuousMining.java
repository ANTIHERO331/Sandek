package net.sandek.client.assistance;

import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.World;

import java.util.List;
import java.util.function.Predicate;

import static net.minecraft.block.Blocks.*;

public class ContinuousMining {
    private static final List<Predicate<BlockState>> SUPPORTED_BLOCK_PRODICATES = ImmutableList.of(
            state -> state.isOf(GRASS_BLOCK) || state.isOf(DIRT),
            state -> state.isOf(SHORT_GRASS) || state.isOf(TALL_GRASS) || state.isOf(FERN) || state.isOf(LARGE_FERN),
            state -> state.isIn(BlockTags.PLANKS),
            state -> state.isIn(BlockTags.FLOWERS),
            state -> state.isIn(BlockTags.ICE),
            state -> state.isIn(BlockTags.BANNERS),
            state -> state.isIn(BlockTags.BEDS),
            state -> state.isIn(BlockTags.FENCE_GATES),
            state -> state.isIn(BlockTags.WOODEN_FENCES),
            state -> state.isIn(BlockTags.WALLS)
    );

    public static boolean match(BlockState rule, BlockState target) {
        return SUPPORTED_BLOCK_PRODICATES.stream().anyMatch(predicate -> predicate.test(rule) && predicate.test(target));
    }

    public static boolean isTargetBlockMatching(World world, BlockState rule, BlockState target) {
        if (world == null) throw new UnsupportedOperationException("Matching check can only used in world");

        return target.isOf(rule.getBlock()) || match(rule, target);
    }
}
