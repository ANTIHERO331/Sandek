package net.sandek.block;

import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.ColorCode;
import net.minecraft.util.Identifier;
import net.sandek.main.registry.SandekRegistry;

public class SandekFallingBlockManager {
    public static final SandekRegistry<Block, FallingBlock> FALLING_BLOCK = SandekRegistry.of("falling_block");

    public static void register(Block block) {
        register(block, -16777216);
    }

    public static void register(Block block, int dustColor) {
        register(block, new ColoredFallingBlock(new ColorCode(dustColor), AbstractBlock.Settings.copy(block)));
    }

    public static void register(Block block, FallingBlock entry) {
        FALLING_BLOCK.register(block, entry);
    }

    public static void bootstrap() {
        FALLING_BLOCK.forEach((block, fallingBlock) -> {
            Identifier originId = Registries.BLOCK.getId(block);
            BlockItem blockItem = new BlockItem(fallingBlock, new Item.Settings());

            Registry.register(Registries.BLOCK, originId, fallingBlock);
            Registry.register(Registries.ITEM, originId, blockItem);
            Item.BLOCK_ITEMS.replace(block, blockItem);
        });
    }

    static {
        register(Blocks.DIRT, 0x49372c);
        register(Blocks.COARSE_DIRT, 0x49372c);
        register(Blocks.SOUL_SAND, 0x49372c);
        register(Blocks.SOUL_SOIL, 0x49372c);
        register(Blocks.MUD);
    }
}
