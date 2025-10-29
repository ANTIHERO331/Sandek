package net.sandek.item.tool;

import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

public class MattockItem extends HoeItem {
    public MattockItem(ToolMaterial toolMaterial, Settings settings) {
        super(toolMaterial, settings.component(DataComponentTypes.TOOL, toolMaterial.createComponent(BlockTags.SHOVEL_MINEABLE)));
    }

    public TagKey<Block> sandek$getEffectiveBlocks() {
        return BlockTags.SHOVEL_MINEABLE;
    }
}
