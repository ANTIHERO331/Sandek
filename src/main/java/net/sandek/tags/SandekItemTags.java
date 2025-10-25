package net.sandek.tags;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekItemTags {
    public static final TagKey<Item> EMPTY = of("empty");
    public static final TagKey<Item> FLINT_TOOLBENCH = of("flint_toolbench");
    public static final TagKey<Item> OBSIDIAN_TOOLBENCH = of("obsidian_toolbench");
    public static final TagKey<Item> COPPER_CRAFTING_TABLE = of("copper_crafting_table");
    public static final TagKey<Item> SILVER_CRAFTING_TABLE = of("silver_crafting_table");
    public static final TagKey<Item> GOLDEN_CRAFTING_TABLE = of("golden_crafting_table");
    public static final TagKey<Item> IRON_CRAFTING_TABLE = of("iron_crafting_table");
    public static final TagKey<Item> WILD_GARNISH_FOODS = of("wild_garnish_foods");
    public static final TagKey<Item> BATTLEAXES = of("battleaxes");
    public static final TagKey<Item> DAGGERS = of("daggers");
    public static final TagKey<Item> HAMMERS = of("hammers");
    public static final TagKey<Item> HATCHETS = of("hatchets");
    public static final TagKey<Item> KNIFES = of("knifes");
    public static final TagKey<Item> SHEARS_TOOLS = of("shears_tools");
    public static final TagKey<Item> SCYTHES = of("scythes");
    public static final TagKey<Item> SICKLES = of("sickles");

    private static TagKey<Item> of(String id) {
        return TagKey.of(RegistryKeys.ITEM, Identifier.of(Sandek.ID, id));
    }

    public static void init() {}
}
