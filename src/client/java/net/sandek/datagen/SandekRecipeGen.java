package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.sandek.tags.SandekItemTags;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static net.sandek.item.SandekItems.*;
import static net.minecraft.item.Items.*;

class SandekRecipeGen extends FabricRecipeProvider {
    public SandekRecipeGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
//        offer2x2CompactingRecipe(exporter, RecipeCategory.MISC, Items.FLINT, FLINT_SHARD);
//        offerShapelessRecipe(exporter, FLINT_SHARD, Items.FLINT, RecipeCategory.MISC.getName(), 4);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, OBSIDIAN_SHARD, RecipeCategory.BUILDING_BLOCKS, Items.OBSIDIAN);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, EMERALD_SHARD, RecipeCategory.MISC, Items.EMERALD);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, DIAMOND_SHARD, RecipeCategory.MISC, Items.DIAMOND);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, QUARTZ_SHARD, RecipeCategory.MISC, Items.QUARTZ);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, COPPER_NUGGET, RecipeCategory.MISC, Items.COPPER_INGOT);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, NETHERITE_NUGGET, RecipeCategory.MISC, Items.NETHERITE_INGOT);
//
//        offerReversibleCompactingRecipesWithReverseRecipeGroup(
//                exporter, RecipeCategory.MISC, SILVER_INGOT, RecipeCategory.BUILDING_BLOCKS, SILVER_BLOCK, "silver_ingot_from_silver_block", "silver_ingot"
//        );
//        offerReversibleCompactingRecipesWithCompactingRecipeGroup(
//                exporter, RecipeCategory.MISC, SILVER_NUGGET, RecipeCategory.MISC, SILVER_INGOT, "silver_ingot_from_nuggets", "silver_ingot"
//        );
//        offerReversibleCompactingRecipesWithReverseRecipeGroup(
//                exporter, RecipeCategory.MISC, MITHRIL_INGOT, RecipeCategory.BUILDING_BLOCKS, MITHRIL_BLOCK, "mithril_ingot_from_mithril_block", "mithril_ingot"
//        );
//        offerReversibleCompactingRecipesWithCompactingRecipeGroup(
//                exporter, RecipeCategory.MISC, MITHRIL_NUGGET, RecipeCategory.MISC, MITHRIL_INGOT, "mithril_ingot_from_nuggets", "mithril_ingot"
//        );
//        offerReversibleCompactingRecipesWithReverseRecipeGroup(
//                exporter, RecipeCategory.MISC, STEEL_INGOT, RecipeCategory.BUILDING_BLOCKS, STEEL_BLOCK, "steel_ingot_from_steel_block", "steel_ingot"
//        );
//        offerReversibleCompactingRecipesWithCompactingRecipeGroup(
//                exporter, RecipeCategory.MISC, STEEL_NUGGET, RecipeCategory.MISC, STEEL_INGOT, "steel_ingot_from_nuggets", "steel_ingot"
//        );
//
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, RAW_SILVER, RecipeCategory.MISC, RAW_SILVER_BLOCK);
//        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, RAW_MITHRIL, RecipeCategory.MISC, RAW_MITHRIL_BLOCK);
//        createShaped(RecipeCategory.TOOLS, FLINT_AXE)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF")
//                .pattern("FS")
//                .pattern("NS")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_AXE) + "1");
//        createShaped(RecipeCategory.TOOLS, FLINT_AXE)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF ")
//                .pattern("FS ")
//                .pattern(" SN")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_AXE) + "2");
//        createShaped(RecipeCategory.TOOLS, FLINT_AXE)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF ")
//                .pattern("FSN")
//                .pattern(" S ")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_AXE) + "3");
//        createShaped(RecipeCategory.TOOLS, FLINT_AXE)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FFN")
//                .pattern("FS ")
//                .pattern(" S ")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_AXE) + "4");
//        createShaped(RecipeCategory.TOOLS, FLINT_HATCHET)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FS")
//                .pattern("NS")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_HATCHET) + "1");
//        createShaped(RecipeCategory.TOOLS, FLINT_HATCHET)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FS ")
//                .pattern(" SN")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_HATCHET) + "2");
//        createShaped(RecipeCategory.TOOLS, FLINT_HATCHET)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FSN")
//                .pattern(" S ")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter, getItemPath(FLINT_HATCHET) + "3");
//        createShaped(RecipeCategory.TOOLS, FLINT_SHOVEL)
//                .input('F', Items.FLINT)
//                .input('S', Items.STICK)
//                .pattern("F")
//                .pattern("S")
//                .pattern("S")
//                .criterion("has_flint", conditionsFromItem(Items.FLINT))
//                .offerTo(exporter);
//
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_AXE)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF")
//                .pattern("FS")
//                .pattern("NS")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_AXE) + "1");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_AXE)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF ")
//                .pattern("FS ")
//                .pattern(" SN")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_AXE) + "2");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_AXE)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FF ")
//                .pattern("FSN")
//                .pattern(" S ")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_AXE) + "3");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_AXE)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FFN")
//                .pattern("FS ")
//                .pattern(" S ")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_AXE) + "4");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_HATCHET)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FS")
//                .pattern("NS")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_HATCHET) + "1");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_HATCHET)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FS ")
//                .pattern(" SN")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_HATCHET) + "2");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_HATCHET)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .input('N', Ingredient.ofItems(SINEW, Items.STRING))
//                .pattern("FSN")
//                .pattern(" S ")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter, getItemPath(OBSIDIAN_HATCHET) + "3");
//        createShaped(RecipeCategory.TOOLS, OBSIDIAN_SHOVEL)
//                .input('F', Items.OBSIDIAN)
//                .input('S', Items.STICK)
//                .pattern("F")
//                .pattern("S")
//                .pattern("S")
//                .criterion("has_obsidian", conditionsFromItem(Items.OBSIDIAN))
//                .offerTo(exporter);
//
//        offerEquipments(exporter, Items.COPPER_INGOT,
//                COPPER_AXE,
//                COPPER_BATTLEAXE,
//                COPPER_BOOTS,
//                COPPER_CHESTPLATE,
//                COPPER_DAGGER,
//                COPPER_HAMMER,
//                COPPER_HATCHET,
//                COPPER_HELMET,
//                COPPER_HOE,
//                COPPER_LEGGINGS,
//                COPPER_MATTOCK,
//                COPPER_PICKAXE,
//                COPPER_SCYTHE,
//                COPPER_SHEARS,
//                COPPER_SHOVEL,
//                COPPER_SWORD
//        );
//        offerEquipments(exporter, SILVER_INGOT,
//                SILVER_AXE,
//                SILVER_BATTLEAXE,
//                SILVER_BOOTS,
//                SILVER_CHESTPLATE,
//                SILVER_DAGGER,
//                SILVER_HAMMER,
//                SILVER_HATCHET,
//                SILVER_HELMET,
//                SILVER_HOE,
//                SILVER_LEGGINGS,
//                SILVER_MATTOCK,
//                SILVER_PICKAXE,
//                SILVER_SCYTHE,
//                SILVER_SHEARS,
//                SILVER_SHOVEL,
//                SILVER_SWORD
//        );
//        offerEquipmentsExcludeVanilla(exporter, Items.GOLD_INGOT,
//                GOLDEN_BATTLEAXE,
//                GOLDEN_DAGGER,
//                GOLDEN_HAMMER,
//                GOLDEN_HATCHET,
//                GOLDEN_MATTOCK,
//                GOLDEN_SCYTHE
//        );
//        offerEquipmentsExcludeVanilla(exporter, Items.IRON_INGOT,
//                IRON_BATTLEAXE,
//                IRON_DAGGER,
//                IRON_HAMMER,
//                IRON_HATCHET,
//                IRON_MATTOCK,
//                IRON_SCYTHE
//        );
//        offerToolbench(exporter, Items.FLINT, Items.OAK_LOG, OAK_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.SPRUCE_LOG, SPRUCE_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.BIRCH_LOG, BIRCH_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.JUNGLE_LOG, JUNGLE_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.ACACIA_LOG, ACACIA_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.CHERRY_LOG, CHERRY_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.DARK_OAK_LOG, DARK_OAK_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.MANGROVE_LOG, MANGROVE_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.CRIMSON_STEM, CRIMSON_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.FLINT, Items.WARPED_STEM, WARPED_FLINT_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.OAK_LOG, OAK_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.SPRUCE_LOG, SPRUCE_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.BIRCH_LOG, BIRCH_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.JUNGLE_LOG, JUNGLE_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.ACACIA_LOG, ACACIA_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.CHERRY_LOG, CHERRY_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.DARK_OAK_LOG, DARK_OAK_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.MANGROVE_LOG, MANGROVE_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.CRIMSON_STEM, CRIMSON_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.OBSIDIAN, Items.WARPED_STEM, WARPED_OBSIDIAN_TOOLBENCH);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.OAK_LOG, OAK_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.SPRUCE_LOG, SPRUCE_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.BIRCH_LOG, BIRCH_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.JUNGLE_LOG, JUNGLE_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.ACACIA_LOG, ACACIA_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.CHERRY_LOG, CHERRY_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.DARK_OAK_LOG, DARK_OAK_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.MANGROVE_LOG, MANGROVE_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.CRIMSON_STEM, CRIMSON_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.COPPER_INGOT, Items.WARPED_STEM, WARPED_COPPER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.OAK_LOG, OAK_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.SPRUCE_LOG, SPRUCE_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.BIRCH_LOG, BIRCH_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.JUNGLE_LOG, JUNGLE_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.ACACIA_LOG, ACACIA_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.CHERRY_LOG, CHERRY_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.DARK_OAK_LOG, DARK_OAK_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.MANGROVE_LOG, MANGROVE_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.CRIMSON_STEM, CRIMSON_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, SILVER_INGOT, Items.WARPED_STEM, WARPED_SILVER_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.OAK_LOG, OAK_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.SPRUCE_LOG, SPRUCE_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.BIRCH_LOG, BIRCH_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.JUNGLE_LOG, JUNGLE_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.ACACIA_LOG, ACACIA_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.CHERRY_LOG, CHERRY_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.DARK_OAK_LOG, DARK_OAK_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.MANGROVE_LOG, MANGROVE_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.CRIMSON_STEM, CRIMSON_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.GOLD_INGOT, Items.WARPED_STEM, WARPED_GOLDEN_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.OAK_LOG, OAK_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.SPRUCE_LOG, SPRUCE_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.BIRCH_LOG, BIRCH_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.JUNGLE_LOG, JUNGLE_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.ACACIA_LOG, ACACIA_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.CHERRY_LOG, CHERRY_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.DARK_OAK_LOG, DARK_OAK_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.MANGROVE_LOG, MANGROVE_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.CRIMSON_STEM, CRIMSON_IRON_CRAFTING_TABLE);
//        offerToolbench(exporter, Items.IRON_INGOT, Items.WARPED_STEM, WARPED_IRON_CRAFTING_TABLE);
//
//        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SINEW, 4)
//                .input(LEATHER)
//                .group("sinew")
//                .criterion("has_leather", conditionsFromItem(LEATHER))
//                .offerTo(exporter);
//        offerFurnace(exporter, CLAY_BALL, CLAY_OVEN);
//        offerFurnace(exporter, TERRACOTTA, TERRACOTTA_OVEN);
//        offerFurnace(exporter, COBBLESTONE, STONE_FURNACE);
//        offerFurnace(exporter, GRANITE, GRANITE_FURNACE);
//        offerFurnace(exporter, DIORITE, DIORITE_FURNACE);
//        offerFurnace(exporter, ANDESITE, ANDESITE_FURNACE);
//        offerFurnace(exporter, NETHERRACK, NETHERRACK_FURNACE);
//        offerFurnace(exporter, COBBLED_DEEPSLATE, DEEPSLATE_FURNACE);
//        offerFurnace(exporter, OBSIDIAN, OBSIDIAN_FURNACE);
//        offerFurnace(exporter, BASALT, BASALT_FURNACE);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, WILD_GARNISH)
                .input(WHEAT_SEEDS)
                .input(Ingredient.fromTag(SandekItemTags.WILD_GARNISH_FOODS), 2)
                .input(BOWL)
                .criterion("has_wild_foods", conditionsFromTag(SandekItemTags.WILD_GARNISH_FOODS))
                .offerTo(exporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, RAW_BONE_STEW)
                .input(BEEF)
                .input(Ingredient.ofItems(BEEF, MUTTON), 2)
                .input(WATER_BOWL)
                .criterion("has_stew_meat", conditionsFromItemPredicates(ItemPredicate.Builder.create().items(BEEF, MUTTON).build()))
                .offerTo(exporter);
        CookingRecipeJsonBuilder.createCampfireCooking(Ingredient.ofItems(RAW_BONE_STEW), RecipeCategory.FOOD, BONE_STEW, 3, 350)
                .criterion("has_bone_stew", conditionsFromItem(RAW_BONE_STEW))
                .offerTo(exporter);
    }

    public static void offerFurnace(RecipeExporter exporter, ItemConvertible input, ItemConvertible output) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, output)
                .input('#', input)
                .pattern("###")
                .pattern("# #")
                .pattern("###")
                .group("furnace")
                .criterion("has_" + Registries.ITEM.getId(input.asItem()).getPath(), conditionsFromItem(input))
                .offerTo(exporter);
    }

    public static void offerEquipmentsExcludeVanilla(RecipeExporter exporter, Item ingredient,
                                                     Item battleaxe,
                                                     Item dagger,
                                                     Item hammer,
                                                     Item hatchet,
                                                     Item mattock,
                                                     Item scythe
    ) {
        createShaped(RecipeCategory.TOOLS, battleaxe)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("X X")
                .pattern("X#X")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, dagger)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("X")
                .pattern("#")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, hammer)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("XXX")
                .pattern("X#X")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, hatchet)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("X#")
                .pattern(" #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, mattock)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("XXX")
                .pattern("X# ")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, scythe)
                .input('#', Items.STICK)
                .input('X', ingredient)
                .pattern("XX#")
                .pattern("  #")
                .pattern("  #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient))
                .offerTo(exporter);
    }

    public static void offerEquipments(RecipeExporter exporter, Item ingredient,
                                       Item axe,
                                       Item battleaxe,
                                       Item boots,
                                       Item chestplate,
                                       Item dagger,
                                       Item hammer,
                                       Item hatchet,
                                       Item helmet,
                                       Item hoe,
                                       Item leggings,
                                       Item mattock,
                                       Item pickaxe,
                                       Item scythe,
                                       Item shears,
                                       Item shovel,
                                       Item sword
    ) {
        createShaped(RecipeCategory.TOOLS, axe).input('#', Items.STICK).input('X', ingredient)
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, battleaxe).input('#', Items.STICK).input('X', ingredient)
                .pattern("X X")
                .pattern("X#X")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, boots).input('X', ingredient)
                .pattern("X X")
                .pattern("X X")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, chestplate).input('X', ingredient)
                .pattern("X X")
                .pattern("XXX")
                .pattern("XXX")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, dagger).input('#', Items.STICK).input('X', ingredient)
                .pattern("X")
                .pattern("#")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, hammer).input('#', Items.STICK).input('X', ingredient)
                .pattern("XXX")
                .pattern("X#X")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, hatchet).input('#', Items.STICK).input('X', ingredient)
                .pattern("X#")
                .pattern(" #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, helmet).input('X', ingredient)
                .pattern("XXX")
                .pattern("X X")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, hoe).input('#', Items.STICK).input('X', ingredient)
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, leggings).input('X', ingredient)
                .pattern("XXX")
                .pattern("X X")
                .pattern("X X")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, mattock).input('#', Items.STICK).input('X', ingredient)
                .pattern("XXX")
                .pattern("X# ")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, pickaxe).input('#', Items.STICK).input('X', ingredient)
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, scythe).input('#', Items.STICK).input('X', ingredient)
                .pattern("XX#")
                .pattern("  #")
                .pattern("  #")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, shears).input('X', ingredient)
                .pattern("X ")
                .pattern(" X")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.TOOLS, shovel).input('#', Items.STICK).input('X', ingredient)
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
        createShaped(RecipeCategory.COMBAT, sword).input('#', Items.STICK).input('X', ingredient)
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .criterion("has_" + getItemPath(ingredient), conditionsFromItem(ingredient)).offerTo(exporter);
    }

    public static void offerToolbench(RecipeExporter exporter, @NotNull ItemConvertible ingredient, ItemConvertible log, ItemConvertible output) {
        createShaped(RecipeCategory.DECORATIONS, output)
                .input('X', ingredient)
                .input('#', Items.STICK)
                .input('S', Ingredient.ofItems(SINEW, Items.STRING))
                .input('L', log)
                .pattern("SX")
                .pattern("L#")
                .criterion("has_" + Registries.ITEM.getId(ingredient.asItem()).getPath(), conditionsFromItem(ingredient))
                .offerTo(exporter);
    }

    public static void offerCraftingTable(RecipeExporter exporter, ItemConvertible ingredient, ItemConvertible planks, ItemConvertible output) {
        createShaped(RecipeCategory.DECORATIONS, output)
                .input('X', ingredient)
                .input('#', Items.STICK)
                .input('L', Items.LEATHER)
                .input('P', planks)
                .pattern("SX")
                .pattern("L#")
                .criterion("has_" + Registries.ITEM.getId(ingredient.asItem()).getPath(), conditionsFromItem(ingredient))
                .offerTo(exporter);
    }

    public static ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output) {
        return createShaped(category, output, 1);
    }

    public static ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output, int outputCount) {
        return ShapedRecipeJsonBuilder.create(category, output, outputCount);
    }

    public static ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output) {
        return createShapeless(category, output, 1);
    }

    public static ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output, int outputCount) {
        return ShapelessRecipeJsonBuilder.create(category, output, outputCount);
    }
}
