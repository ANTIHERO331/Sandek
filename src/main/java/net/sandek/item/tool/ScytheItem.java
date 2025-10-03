package net.sandek.item.tool;

import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolMaterial;
import net.sandek.tags.SandekBlockTags;

public class ScytheItem extends MiningToolItem {
    public ScytheItem(ToolMaterial material, Settings settings) {
        super(material, SandekBlockTags.SCYHTE_MINEABLE, settings);
    }
}
