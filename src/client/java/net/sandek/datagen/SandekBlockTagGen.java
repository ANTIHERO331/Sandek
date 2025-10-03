package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.sandek.block.SandekBlocks;
import net.sandek.tags.SandekBlockTags;

import java.util.concurrent.CompletableFuture;

class SandekBlockTagGen extends FabricTagProvider<Block> {
    public SandekBlockTagGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.BLOCK, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(SandekBlockTags.SCYHTE_MINEABLE)
                .add(Blocks.SHORT_GRASS)
                .add(Blocks.TALL_GRASS)
                .add(Blocks.SEAGRASS)
                .add(Blocks.TALL_SEAGRASS)
                .addOptionalTag(BlockTags.TALL_FLOWERS)
                .addOptionalTag(BlockTags.CROPS);
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(SandekBlocks.STEEL_BLOCK)
                .add(SandekBlocks.SILVER_BLOCK)
                .add(SandekBlocks.SILVER_ORE)
                .add(SandekBlocks.DEEPSLATE_SILVER_ORE)
                .add(SandekBlocks.RAW_SILVER_BLOCK)
                .add(SandekBlocks.MITHRIL_BLOCK)
                .add(SandekBlocks.MITHRIL_ORE)
                .add(SandekBlocks.DEEPSLATE_MITHRIL_ORE)
                .add(SandekBlocks.RAW_MITHRIL_BLOCK);
        getOrCreateTagBuilder(SandekBlockTags.GRASSES)
                .add(Blocks.TALL_GRASS)
                .add(Blocks.SHORT_GRASS)
                .add(Blocks.FERN)
                .add(Blocks.LARGE_FERN)
                .add(Blocks.SEAGRASS)
                .add(Blocks.TALL_SEAGRASS);
    }
}
