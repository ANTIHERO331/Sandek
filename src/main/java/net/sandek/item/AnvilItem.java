package net.sandek.item;

import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.ActionResult;

public class AnvilItem extends BlockItem {
    public AnvilItem(ToolMaterial material, Block block, Settings settings) {
        super(block, settings.maxCount(1).maxDamage(material.getDurability() * 31));
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        return super.useOnBlock(context);
    }
}
