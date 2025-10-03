package net.sandek.api;

import net.minecraft.block.Block;
import net.minecraft.registry.tag.TagKey;

public interface EffectiveBlocksAccessor {
    TagKey<Block> sandek$getEffectiveBlocks();
}
