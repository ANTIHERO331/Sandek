package net.sandek.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.sandek.item.tool.ExtraToolMaterials;
import net.sandek.main.Sandek;

import static net.minecraft.block.AbstractBlock.Settings.create;
import static net.sandek.block.BlockFactory.*;

public class SandekBlocks {
    public static final Block SILVER_ORE = register("silver_ore", createNormal(create().mapColor(MapColor.LIGHT_GRAY).requiresTool().strength(2.5f).sounds(BlockSoundGroup.STONE)));
    public static final Block DEEPSLATE_SILVER_ORE = register("deepslate_silver_ore", createNormal(create().mapColor(MapColor.GRAY).requiresTool().strength(3.75f).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block MITHRIL_ORE = register("mithril_ore", createNormal(create().mapColor(MapColor.LIGHT_BLUE).requiresTool().strength(3.5f).sounds(BlockSoundGroup.STONE)));
    public static final Block DEEPSLATE_MITHRIL_ORE = register("deepslate_mithril_ore", createNormal(create().mapColor(MapColor.LIGHT_BLUE_GRAY).requiresTool().strength(5.25f).sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block SILVER_BLOCK = register("silver_block", createNormal(create().mapColor(MapColor.LIGHT_GRAY).requiresTool().strength(4.8f).sounds(BlockSoundGroup.METAL)));
    public static final Block STEEL_BLOCK = register("steel_block", createNormal(create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(38.4f).sounds(BlockSoundGroup.METAL)));
    public static final Block MITHRIL_BLOCK = register("mithril_block", createNormal(create().mapColor(MapColor.LIGHT_BLUE_GRAY).requiresTool().strength(76.8f).sounds(BlockSoundGroup.METAL)));
    public static final Block RAW_SILVER_BLOCK = register("raw_silver_block", createNormal(create().mapColor(MapColor.GRAY).requiresTool().strength(2.0f)));
    public static final Block RAW_MITHRIL_BLOCK = register("raw_mithril_block", createNormal(create().mapColor(MapColor.LIGHT_BLUE_GRAY).requiresTool().strength(2.0f)));

    public static final Block OAK_FLINT_TOOLBENCH = register("oak_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_FLINT_TOOLBENCH = register("spruce_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_FLINT_TOOLBENCH = register("birch_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_FLINT_TOOLBENCH = register("jungle_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_FLINT_TOOLBENCH = register("acacia_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_FLINT_TOOLBENCH = register("cherry_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_FLINT_TOOLBENCH = register("dark_oak_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_FLINT_TOOLBENCH = register("mangrove_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_FLINT_TOOLBENCH = register("crimson_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_FLINT_TOOLBENCH = register("warped_flint_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block OAK_OBSIDIAN_TOOLBENCH = register("oak_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_OBSIDIAN_TOOLBENCH = register("spruce_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_OBSIDIAN_TOOLBENCH = register("birch_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_OBSIDIAN_TOOLBENCH = register("jungle_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_OBSIDIAN_TOOLBENCH = register("acacia_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_OBSIDIAN_TOOLBENCH = register("cherry_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_OBSIDIAN_TOOLBENCH = register("dark_oak_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_OBSIDIAN_TOOLBENCH = register("mangrove_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_OBSIDIAN_TOOLBENCH = register("crimson_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_OBSIDIAN_TOOLBENCH = register("warped_obsidian_toolbench", createCraftingTable(1, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block OAK_COPPER_CRAFTING_TABLE = register("oak_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_COPPER_CRAFTING_TABLE = register("spruce_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_COPPER_CRAFTING_TABLE = register("birch_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_COPPER_CRAFTING_TABLE = register("jungle_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_COPPER_CRAFTING_TABLE = register("acacia_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_COPPER_CRAFTING_TABLE = register("cherry_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_COPPER_CRAFTING_TABLE = register("dark_oak_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_COPPER_CRAFTING_TABLE = register("mangrove_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_COPPER_CRAFTING_TABLE = register("crimson_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_COPPER_CRAFTING_TABLE = register("warped_copper_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block OAK_SILVER_CRAFTING_TABLE = register("oak_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_SILVER_CRAFTING_TABLE = register("spruce_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_SILVER_CRAFTING_TABLE = register("birch_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_SILVER_CRAFTING_TABLE = register("jungle_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_SILVER_CRAFTING_TABLE = register("acacia_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_SILVER_CRAFTING_TABLE = register("cherry_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_SILVER_CRAFTING_TABLE = register("dark_oak_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_SILVER_CRAFTING_TABLE = register("mangrove_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_SILVER_CRAFTING_TABLE = register("crimson_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_SILVER_CRAFTING_TABLE = register("warped_silver_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block OAK_GOLDEN_CRAFTING_TABLE = register("oak_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_GOLDEN_CRAFTING_TABLE = register("spruce_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_GOLDEN_CRAFTING_TABLE = register("birch_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_GOLDEN_CRAFTING_TABLE = register("jungle_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_GOLDEN_CRAFTING_TABLE = register("acacia_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_GOLDEN_CRAFTING_TABLE = register("cherry_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_GOLDEN_CRAFTING_TABLE = register("dark_oak_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_GOLDEN_CRAFTING_TABLE = register("mangrove_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_GOLDEN_CRAFTING_TABLE = register("crimson_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_GOLDEN_CRAFTING_TABLE = register("warped_golden_crafting_table", createCraftingTable(2, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block OAK_IRON_CRAFTING_TABLE = register("oak_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block SPRUCE_IRON_CRAFTING_TABLE = register("spruce_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BIRCH_IRON_CRAFTING_TABLE = register("birch_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block JUNGLE_IRON_CRAFTING_TABLE = register("jungle_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block ACACIA_IRON_CRAFTING_TABLE = register("acacia_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHERRY_IRON_CRAFTING_TABLE = register("cherry_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block DARK_OAK_IRON_CRAFTING_TABLE = register("dark_oak_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block MANGROVE_IRON_CRAFTING_TABLE = register("mangrove_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CRIMSON_IRON_CRAFTING_TABLE = register("crimson_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));
    public static final Block WARPED_IRON_CRAFTING_TABLE = register("warped_iron_crafting_table", createCraftingTable(3, create().strength(1.6f).sounds(BlockSoundGroup.WOOD)));

    public static final Block CLAY_OVEN = register("clay_oven", createOven(1, 0.5f, BlockSoundGroup.GRAVEL));
    public static final Block TERRACOTTA_OVEN = register("terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.0f)));
    public static final Block WHITE_TERRACOTTA_OVEN = register("white_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.0f)));
    public static final Block ORANGE_TERRACOTTA_OVEN = register("orange_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).strength(1.0f)));
    public static final Block MAGENTA_TERRACOTTA_OVEN = register("magenta_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_MAGENTA).strength(1.0f)));
    public static final Block LIGHT_BLUE_TERRACOTTA_OVEN = register("light_blue_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).strength(1.0f)));
    public static final Block YELLOW_TERRACOTTA_OVEN = register("yellow_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_YELLOW).strength(1.0f)));
    public static final Block LIME_TERRACOTTA_OVEN = register("lime_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIME).strength(1.0f)));
    public static final Block PINK_TERRACOTTA_OVEN = register("pink_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PINK).strength(1.0f)));
    public static final Block GRAY_TERRACOTTA_OVEN = register("gray_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GRAY).strength(1.0f)));
    public static final Block LIGHT_GRAY_TERRACOTTA_OVEN = register("light_gray_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).strength(1.0f)));
    public static final Block CYAN_TERRACOTTA_OVEN = register("cyan_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_CYAN).strength(1.0f)));
    public static final Block PURPLE_TERRACOTTA_OVEN = register("purple_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PURPLE).strength(1.0f)));
    public static final Block BLUE_TERRACOTTA_OVEN = register("blue_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BLUE).strength(1.0f)));
    public static final Block BROWN_TERRACOTTA_OVEN = register("brown_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).strength(1.0f)));
    public static final Block GREEN_TERRACOTTA_OVEN = register("green_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GREEN).strength(1.0f)));
    public static final Block RED_TERRACOTTA_OVEN = register("red_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GREEN).strength(1.0f)));
    public static final Block BLACK_TERRACOTTA_OVEN = register("black_terracotta_oven", new TerracottaOvenBlock(1, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BLACK).strength(1.0f)));
    public static final Block SANDSTONE_FURNACE = register("sandstone_furnace", createFurnace(1, 1.0f));
    public static final Block RED_SANDSTONE_FURNACE = register("red_sandstone_furnace", createFurnace(1, 1.0f));
    public static final Block SMOKER = register("smoker", createSmoker(2, 2.4f));
    public static final Block STONE_FURNACE = register("stone_furnace", createFurnace(2, 2.0f));
    public static final Block GRANITE_FURNACE = register("granite_furnace", createFurnace(2, 2.0f));
    public static final Block DIORITE_FURNACE = register("diorite_furnace", createFurnace(2, 2.0f));
    public static final Block ANDESITE_FURNACE = register("andsite_furnace", createFurnace(2, 2.0f));
    public static final Block NETHERRACK_FURNACE = register("netherrack_furnace", createFurnace(2, 8.0f));
    public static final Block DEEPSLATE_FURNACE = register("deepslate_furnace", createFurnace(2, 3.0f));
    public static final Block OBSIDIAN_FURNACE = register("obsidian_furnace", createFurnace(2, 3.0f));
    public static final Block BASALT_FURNACE = register("basalt_furnace", createFurnace(3, 4.0f));
    public static final Block STONE_BLASTING_FURNACE = register("stone_blasting_furnace", createBlaster(3, 2.0f));
    public static final Block GRANITE_BLASTING_FURNACE = register("granite_blasting_furnace", createBlaster(3, 2.0f));
    public static final Block DIORITE_BLASTING_FURNACE = register("diorite_blasting_furnace", createBlaster(3, 2.0f));
    public static final Block ANDESITE_BLASTING_FURNACE = register("andsite_blasting_furnace", createBlaster(3, 2.0f));
    public static final Block DEEPSLATE_BLASTING_FURNACE = register("deepslate_blasting_furnace", createBlaster(3, 3.0f));
    public static final Block OBSIDIAN_BLASTING_FURNACE = register("obsidian_blasting_furnace", createBlaster(4, 3.0f));
    public static final Block BASALT_BLASTING_FURNACE = register("basalt_blasting_furnace", createBlaster(5, 4.0f));

    public static final Block COPPER_ANVIL = register("copper_anvil", createAnvil(1, ExtraToolMaterials.COPPER));
    public static final Block SILVER_ANVIL = register("silver_anvil", createAnvil(1, ExtraToolMaterials.SILVER));
    public static final Block GOLDEN_ANVIL = register("golden_anvil", createAnvil(1, ToolMaterials.GOLD));
    public static final Block IRON_ANVIL = register("iron_anvil", createAnvil(1, ToolMaterials.IRON));
    public static final Block STEEL_ANVIL = register("steel_anvil", createAnvil(1, ExtraToolMaterials.STEEL));
    public static final Block MITHRIL_ANVIL = register("mithril_anvil", createAnvil(1, ExtraToolMaterials.MITHRIL));

    private static Block register(String id, Block entry) {
        return register(Identifier.of(Sandek.ID, id), entry);
    }

    private static Block register(Identifier identifier, Block entry) {
        return Registry.register(Registries.BLOCK, identifier, entry);
    }

    public static void init() {}
}
