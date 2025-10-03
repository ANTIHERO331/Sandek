package net.sandek.client.assistance;

import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.World;

import java.util.List;

public class ContinuousMining {
    public static final List<TagKey<Block>> SUPPORTED_BLOCK_MATCHINGS = ImmutableList.of(
            BlockTags.LUSH_GROUND_REPLACEABLE,
            BlockTags.DIRT,
            BlockTags.PLANKS,
            BlockTags.FLOWERS,
            BlockTags.ICE,
            BlockTags.BANNERS,
            BlockTags.BEDS,
            BlockTags.FENCE_GATES,
            BlockTags.WOODEN_FENCES,
            BlockTags.WALLS
    );

    public static boolean match(BlockState rule, BlockState target) {
        return SUPPORTED_BLOCK_MATCHINGS.stream().anyMatch(blockTagKey -> target.isIn(blockTagKey) && rule.isIn(blockTagKey));
    }

    public static boolean isTargetBlockMatching(World world, BlockState rule, BlockState target) {
        if (world == null) throw new UnsupportedOperationException("Matching check can only used in world");

        return target.isOf(rule.getBlock()) || match(rule, target);
    }
}
