package net.sandek.crafting;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sandek.item.SandekItems;
import net.sandek.main.registry.SandekRegistries;
import net.sandek.tags.SandekItemTags;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.Objects;

import static net.sandek.crafting.RecipeLevels.*;

public class RecipeProperties {
    private static final  List<Identifier> REMOVAL_RECIPE = Lists.newArrayList();

    public static int getCraftingRecipeLevel(String id) {
        return getCraftingRecipeLevel(Identifier.tryParse(id));
    }

    public static int getCraftingRecipeLevel(RecipeEntry<CraftingRecipe> recipe) {
        return getCraftingRecipeLevel(recipe.id());
    }

    public static int getCraftingRecipeLevel(Identifier recipeId) {
        return SandekRegistries.CRAFTING_RECIPE_LEVEL.getOrDefault(recipeId, REQUIRES_STONE);
    }

    public static int getCookingRecipeLevel(RecipeEntry<? extends AbstractCookingRecipe> cookingRecipe) {
        return getCookingRecipeLevel(cookingRecipe.id());
    }

    public static int getCookingRecipeLevel(Identifier recipeId) {
        return SandekRegistries.COOKING_RECIPE_LEVEL.getOrDefault(recipeId, 1);
    }

    public static boolean isRemoved(RecipeEntry<CraftingRecipe> recipeEntry) {
        return REMOVAL_RECIPE.stream().anyMatch(identifier -> identifier.equals(recipeEntry.id()));
    }

    public static void addCraftingRecipeLevel(TagKey<Item> items, int level) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(items))
            addCraftingRecipeLevel(registryEntry.value(), level);
    }

    public static void addCraftingRecipeLevel(Item item, int level) {
        addCraftingRecipeLevel(Registries.ITEM.getId(item), level);
    }

    public static void addCraftingRecipeLevel(String recipeId, int level) {
        addCraftingRecipeLevel(Identifier.tryParse(recipeId), level);
    }

    public static void addCraftingRecipeLevel(Identifier recipeId, int level) {
        SandekRegistries.register(SandekRegistries.CRAFTING_RECIPE_LEVEL, recipeId, level);
    }

    public static void addCookingRecipeLevel(TagKey<Item> items, int level) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(items)) {
            addCookingRecipeLevel(registryEntry.value(), level);
        }
    }

    public static void addCookingRecipeLevel(Item item, int level) {
        addCookingRecipeLevel(Registries.ITEM.getId(item), level);
    }

    public static void addCookingRecipeLevel(String idWithNameSpace, int level) {
        addCookingRecipeLevel(Identifier.tryParse(idWithNameSpace), level);
    }

    public static void addCookingRecipeLevel(Identifier id, int level) {
        SandekRegistries.register(SandekRegistries.COOKING_RECIPE_LEVEL, id, level);
    }

    public static void addRemovalRecipe(Item item) {
        addRemovalRecipe(Registries.ITEM.getId(item));
    }

    public static void addRemovalRecipe(String id) {
        addRemovalRecipe(Identifier.tryParse(id));
    }

    public static void addRemovalRecipe(Identifier id) {
        if (id == null || !Objects.equals(id.getNamespace(), Identifier.DEFAULT_NAMESPACE))
            throw new RuntimeException("Added non vanilla recipe: " + id + " to removal recipe list. If you want to delete the recipe you added, please remove it directly!");
        REMOVAL_RECIPE.add(id);
    }

    public static void load() {
        initCraftingRecipeLevels();
        initCookingRecipeLevels();
        initRemovalRecipes();
    }

    public static void unload() {
        SandekRegistries.CRAFTING_RECIPE_LEVEL.clear();
        SandekRegistries.COOKING_RECIPE_LEVEL.clear();
        REMOVAL_RECIPE.clear();
    }

    private static void initCookingRecipeLevels() {
        addCookingRecipeLevel("minecraft:iron_ingot_from_smelting_deepslate_iron_ore", 2);
        addCookingRecipeLevel("minecraft:iron_ingot_from_smelting_iron_ore", 2);
        addCookingRecipeLevel("minecraft:iron_ingot_from_smelting_raw_iron", 2);
        addCookingRecipeLevel("minecraft:copper_ingot_from_smelting_deepslate_copper_ore", 2);
        addCookingRecipeLevel("minecraft:copper_ingot_from_smelting_copper_ore", 2);
        addCookingRecipeLevel("minecraft:copper_ingot_from_smelting_raw_copper", 2);
        addCookingRecipeLevel("minecraft:gold_ingot_from_smelting_deepslate_gold_ore", 2);
        addCookingRecipeLevel("minecraft:gold_ingot_from_smelting_gold_ore", 2);
        addCookingRecipeLevel("minecraft:gold_ingot_from_smelting_nether_gold_ore", 2);
        addCookingRecipeLevel("minecraft:gold_ingot_from_smelting_raw_gold", 2);
    }

    private static void initCraftingRecipeLevels() {
        addCraftingRecipeLevel(Items.STICK, AT_INVENTORY);
        addCraftingRecipeLevel("minecraft:stick_from_bamboo_item", AT_INVENTORY);
        addCraftingRecipeLevel(Items.COPPER_BLOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_BLOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLD_BLOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.RAW_COPPER_BLOCK, REQUIRES_STONE);
        addCraftingRecipeLevel(SandekItems.RAW_SILVER_BLOCK, REQUIRES_STONE);
        addCraftingRecipeLevel(Items.RAW_GOLD_BLOCK, REQUIRES_STONE);
        addCraftingRecipeLevel(SandekItemTags.FLINT_TOOLBENCH, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItemTags.OBSIDIAN_TOOLBENCH, AT_INVENTORY);
        addCraftingRecipeLevel("minecraft:sugar_from_honey_bottle", AT_INVENTORY);
        addCraftingRecipeLevel("minecraft:sugar_from_sugar_cane", AT_INVENTORY);

        addCraftingRecipeLevel(SandekItemTags.COPPER_CRAFTING_TABLE, REQUIRES_STONE);
        addCraftingRecipeLevel(SandekItems.COPPER_SWORD, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_PICKAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_AXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_SHOVEL, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_HOE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_DAGGER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_HAMMER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_HATCHET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_BATTLEAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_MATTOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_SCYTHE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_KNIFE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_HELMET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_CHESTPLATE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_LEGGINGS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_BOOTS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.COPPER_SHEARS, REQUIRES_BASE_METAL);

        addCraftingRecipeLevel(SandekItemTags.SILVER_CRAFTING_TABLE, REQUIRES_STONE);
        addCraftingRecipeLevel(SandekItems.SILVER_SWORD, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_PICKAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_AXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SHOVEL, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HOE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_DAGGER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HAMMER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HATCHET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_BATTLEAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_MATTOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SCYTHE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_KNIFE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HELMET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_CHESTPLATE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_LEGGINGS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_BOOTS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SHEARS, REQUIRES_BASE_METAL);

        addCraftingRecipeLevel(SandekItemTags.GOLDEN_CRAFTING_TABLE, REQUIRES_STONE);
        addCraftingRecipeLevel(Items.GOLDEN_SWORD, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_PICKAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_AXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_SHOVEL, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_HOE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_DAGGER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_HAMMER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_HATCHET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_BATTLEAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_MATTOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_SCYTHE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_HELMET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_CHESTPLATE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_LEGGINGS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.GOLDEN_BOOTS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.GOLDEN_SHEARS, REQUIRES_BASE_METAL);

        addCraftingRecipeLevel(SandekItemTags.SILVER_CRAFTING_TABLE, REQUIRES_STONE);
        addCraftingRecipeLevel(SandekItems.SILVER_SWORD, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_PICKAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_AXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SHOVEL, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HOE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_DAGGER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HAMMER, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HATCHET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_BATTLEAXE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_MATTOCK, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SCYTHE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_KNIFE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_HELMET, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_CHESTPLATE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_LEGGINGS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_BOOTS, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(SandekItems.SILVER_SHEARS, REQUIRES_BASE_METAL);

        addCraftingRecipeLevel(SandekItemTags.IRON_CRAFTING_TABLE, REQUIRES_BASE_METAL);
        addCraftingRecipeLevel(Items.IRON_SWORD, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_PICKAXE, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_AXE, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_SHOVEL, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_HOE, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_DAGGER, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_HAMMER, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_HATCHET, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_BATTLEAXE, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_MATTOCK, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_SCYTHE, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_KNIFE, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_HELMET, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_CHESTPLATE, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_LEGGINGS, REQUIRES_IRON);
        addCraftingRecipeLevel(Items.IRON_BOOTS, REQUIRES_IRON);
        addCraftingRecipeLevel(SandekItems.IRON_SHEARS, REQUIRES_IRON);

        addCraftingRecipeLevel(Items.TORCH, AT_INVENTORY);
        addCraftingRecipeLevel(Items.REDSTONE_TORCH, AT_INVENTORY);
        addCraftingRecipeLevel(ItemTags.PLANKS, REQUIRES_STONE);

        addCraftingRecipeLevel(SandekItems.COPPER_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItems.SILVER_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(Items.GOLD_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(Items.IRON_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItems.STEEL_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItems.MITHRIL_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItems.NETHERITE_NUGGET, AT_INVENTORY);
        addCraftingRecipeLevel(SandekItems.WILD_GARNISH, AT_INVENTORY);
        addCraftingRecipeLevel(Items.HAY_BLOCK, AT_INVENTORY);

        addCraftingRecipeLevel("sandek:flint", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:flint_hatchet1", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:flint_hatchet2", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:flint_hatchet3", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:flint_shard_from_flint", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:sinew", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:experience_from_experience_bottle", AT_INVENTORY);
        addCraftingRecipeLevel("sandek:string_from_wools", AT_INVENTORY);
    }

    private static void initRemovalRecipes() {
        addRemovalRecipe(Items.CRAFTING_TABLE);
        addRemovalRecipe(Items.FURNACE);
        addRemovalRecipe(Items.BLAST_FURNACE);
        addRemovalRecipe(Items.SMOKER);
        addRemovalRecipe(Items.DIAMOND_AXE);
        addRemovalRecipe(Items.DIAMOND_BOOTS);
        addRemovalRecipe(Items.DIAMOND_CHESTPLATE);
        addRemovalRecipe(Items.DIAMOND_HELMET);
        addRemovalRecipe(Items.DIAMOND_HOE);
        addRemovalRecipe(Items.DIAMOND_LEGGINGS);
        addRemovalRecipe(Items.DIAMOND_PICKAXE);
        addRemovalRecipe(Items.DIAMOND_SHOVEL);
        addRemovalRecipe(Items.DIAMOND_SWORD);
        addRemovalRecipe(Items.STONE_AXE);
        addRemovalRecipe(Items.STONE_HOE);
        addRemovalRecipe(Items.STONE_PICKAXE);
        addRemovalRecipe(Items.STONE_SHOVEL);
        addRemovalRecipe(Items.STONE_SWORD);
        addRemovalRecipe(Items.WOODEN_AXE);
        addRemovalRecipe(Items.WOODEN_HOE);
        addRemovalRecipe(Items.WOODEN_PICKAXE);
        addRemovalRecipe(Items.WOODEN_SWORD);
        addRemovalRecipe(Items.SHEARS);
        addRemovalRecipe(Items.MELON);
    }
}
