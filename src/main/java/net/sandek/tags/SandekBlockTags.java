package net.sandek.tags;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekBlockTags {
    public static final TagKey<Block> EMPTY = of("empty");
    public static final TagKey<Block> SCYHTE_MINEABLE = of("mineable/scythe");
    public static final TagKey<Block> GRASSES = of("grasses");
    public static final TagKey<Block> SHEARS_MINEABLE = of("mineable/shears");

    private static TagKey<Block> of(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Sandek.ID, id));
    }

    public static void init() {}
}
