package net.sandek.block;

import net.minecraft.block.Blocks;
import net.sandek.main.registry.SandekRegistries;

public class SandekReplaceableBlocks {
    public static void init() {}

    static {
        SandekRegistries.DROPPABLE_REPLACEABLE_BLOCK.register(Blocks.TORCH);
        SandekRegistries.DROPPABLE_REPLACEABLE_BLOCK.register(Blocks.SOUL_TORCH);
    }
}
