package net.sandek.crafting;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;
import net.sandek.block.RemappedHardnesses;
import net.sandek.main.Sandek;
import net.sandek.main.registry.SandekRegistries;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static net.minecraft.item.Items.*;
import static net.sandek.item.SandekItems.*;

public class ItemDifficulty {
    private static final List<BlockItem> BLOCK_ITEMS = Lists.newArrayList();
    private static final List<Item> ITEM_IGNORE_RECIPES = Lists.newArrayList();
    private static final List<Item> ITEM_HAS_NO_RECIPE = Lists.newArrayList();
    private static final List<Item> ITEM_HAS_RECIPE = Lists.newArrayList();
    private static final List<Item> BLOCK_ITEM_REFUSES_HARDNESS = Lists.newArrayList();
    private final Map<Item, Integer> difficultyCache = Maps.newHashMap();
    private final Set<Item> calculatingItems = Sets.newHashSet(); // Detect cyclic dependency
    private final World world;
    private final RecipeManager recipeManager;

    public static ItemDifficulty load(World world) {
        ItemDifficulty register = new ItemDifficulty(world);
        register.init();
        return register;
    }

    public static void unload() {
        SandekRegistries.ITEM_DIFFICULTY.clear();
    }

    public static double getDifficulty(Item item) {
        return SandekRegistries.ITEM_DIFFICULTY.getOrDefault(item, 25d);
    }

    public static void addItemsIgnoreRecipe(Item item) {
        ITEM_IGNORE_RECIPES.add(item);
    }

    private ItemDifficulty(World world) {
        this.world = world;
        this.recipeManager = world.getRecipeManager();
    }

    public void init() {
        initLists();
        initBlockItemDifficulty();
        initNoRecipeItemDifficulty();
        initRecipedItemDifficulty();

        setDifficulty(SUGAR_CANE, 100);
        setDifficulty(FLINT, 100);
        setDifficulty(LEATHER, 100);
        setDifficulty(STICK, 25);
        setDifficulty(COPPER_INGOT, 400);
        setDifficulty(COPPER_NUGGET, 400d / 9);
        setDifficulty(SILVER_INGOT, 400);
        setDifficulty(SILVER_NUGGET, 400d / 9);
        setDifficulty(GOLD_INGOT, 400);
        setDifficulty(GOLD_NUGGET, 400d / 9);
        setDifficulty(IRON_INGOT, 800);
        setDifficulty(IRON_NUGGET, 800d / 9);
        setDifficulty(STEEL_INGOT, 1600);
        setDifficulty(STEEL_NUGGET, 1600d / 9);
        setDifficulty(MITHRIL_INGOT, 6400);
        setDifficulty(MITHRIL_NUGGET, 6400d / 9);
        setDifficulty(DIAMOND, 1600);
        setDifficulty(DIAMOND_SHARD, 1600d / 9);
        setDifficulty(EMERALD, 800);
        setDifficulty(EMERALD_SHARD, 800d / 9);
        setDifficulty(ENDER_PEARL, 100);
        setDifficulty(BRICK, 100);
        setDifficulty(BONE, 100);
        setDifficulty(BLAZE_ROD, 200);
        setDifficulty(GLASS_BOTTLE, 100);
    }

    private void initLists() {
        Registries.ITEM.forEach(item -> {
            if (item instanceof BlockItem blockItem) BLOCK_ITEMS.add(blockItem);
        });
        initItemHasNoRecipe();
        initItemHasRecipe();
    }

    private void initBlockItemDifficulty() {
        if (isWorldInvalid()) return;
        BLOCK_ITEMS.forEach(item -> setDifficulty(item, RemappedHardnesses.get(item.getBlock(), world) * 100));
    }

    private void initItemHasNoRecipe() {
        if (isWorldInvalid()) return;
        outer:
        for (Item item : Registries.ITEM) {
            if (item instanceof BlockItem) continue;
            List<RecipeEntry<CraftingRecipe>> craftingRecipes = recipeManager.listAllOfType(RecipeType.CRAFTING);
            for (RecipeEntry<CraftingRecipe> recipe : craftingRecipes) {
                if (RecipeProperties.isRemoved(recipe) && craftingRecipes.size() == 1) break;
                if (recipe.value().getResult(world.getRegistryManager()).isOf(item)) continue outer;
            }
            ITEM_HAS_NO_RECIPE.add(item);
        }
    }

    private void initItemHasRecipe() {
        if (isWorldInvalid()) return;
        outer:
        for (Item item : Registries.ITEM) {
            if (item instanceof BlockItem) continue;
            for (RecipeEntry<CraftingRecipe> recipe : recipeManager.listAllOfType(RecipeType.CRAFTING)) {
                if (RecipeProperties.isRemoved(recipe)) continue;
                if (recipe.value().getResult(world.getRegistryManager()).isOf(item)) {
                    ITEM_HAS_RECIPE.add(item);
                    continue outer;
                }
            }
        }
    }

    private void initNoRecipeItemDifficulty() {
        for (Item item : ITEM_HAS_NO_RECIPE) {
            setDifficulty(item, 25);
        }
    }

    private void initRecipedItemDifficulty() {
        difficultyCache.clear();
        calculatingItems.clear();

        for (Item item : ITEM_HAS_RECIPE) {
            if (ITEM_IGNORE_RECIPES.contains(item)) setDifficulty(item, 25);
            else setDifficulty(item, getDifficultyForItem(item, IntArrayList.of()));
        }
    }

    public void setDifficulty(Item item, double difficulty) {
        setDifficulty(item, difficulty, true);
    }

    public void setDifficulty(Item item, double difficulty, boolean override) {
        SandekRegistries.register(SandekRegistries.ITEM_DIFFICULTY, item, difficulty, () -> {
            if (override) SandekRegistries.tryReplace(SandekRegistries.ITEM_DIFFICULTY, item, difficulty);
            return override;
        });
    }

    private boolean isItemHasRecipe(Item item) {
        return ITEM_HAS_RECIPE.contains(item) && !SandekRegistries.isRegistryContainsKey(SandekRegistries.ITEM_DIFFICULTY, item);
    }

    private boolean isItemRecipeIgnored(Item item) {
        return ITEM_IGNORE_RECIPES.contains(item) && !SandekRegistries.isRegistryContainsKey(SandekRegistries.ITEM_DIFFICULTY, item);
    }

    private DefaultedList<Ingredient> getIngredients(Item item) {
        if (isWorldInvalid()) return DefaultedList.of();
        DefaultedList<Ingredient> returnValue = DefaultedList.of();
        for (RecipeEntry<CraftingRecipe> recipe : recipeManager.listAllOfType(RecipeType.CRAFTING)) {
            if (recipe.value().getResult(world.getRegistryManager()).isOf(item)) {
                if (RecipeProperties.isRemoved(recipe)) continue;
                returnValue.addAll(recipe.value().getIngredients());
            }
        }
        return returnValue;
    }

    private int getDifficultyForItem(Item item, IntList itemDifficulties) {
        if (difficultyCache.containsKey(item)) return difficultyCache.get(item);
        if (calculatingItems.contains(item)) { // Check cyclic recipe dependency
            Sandek.LOGGER.debug("Cyclic recipe dependency detected for item: {}", item);
            return 25;
        }

        calculatingItems.add(item);
        DefaultedList<Ingredient> ingredients = getIngredients(item);
        IntList difficulties = IntArrayList.of();

        for (Ingredient ingredient : ingredients) {
            ItemStack[] stacks = ingredient.getMatchingStacks();
            if (stacks.length == 0) continue;

            int minDifficulty = Integer.MAX_VALUE;
            for (ItemStack stack : stacks) {
                Item stackItem = stack.getItem();
                int cachedDifficulty;
                if (isItemHasRecipe(stackItem) && !isItemRecipeIgnored(stackItem))
                    cachedDifficulty = getDifficultyForItem(stackItem, /*stack.isOf(item) ? itemDifficulties : */IntArrayList.of());
                else cachedDifficulty = (int) getDifficulty(item);

                if (cachedDifficulty < minDifficulty) minDifficulty = cachedDifficulty;
            }
            if (minDifficulty == Integer.MAX_VALUE) continue;
            difficulties.add(minDifficulty);
        }

        int totalDifficulty = difficulties.isEmpty() ? 25 : difficulties.intStream().sum();
        difficultyCache.put(item, totalDifficulty);
        calculatingItems.remove(item);

        return totalDifficulty;
    }

    private boolean isWorldInvalid() {
        return world == null;
    }

    public static class Calculator {
        private final CraftingResultInventory resultSlot;
        private final RecipeInputInventory input;

        private Calculator(CraftingResultInventory resultSlot, RecipeInputInventory input) {
            this.resultSlot = resultSlot;
            this.input = input;
        }

        @Contract(value = "_, _ -> new", pure = true)
        public static @NotNull ItemDifficulty.Calculator create(CraftingResultInventory resultSlot, RecipeInputInventory input) {
            return new Calculator(resultSlot, input);
        }

        public double calculateTotalCraftingTick(int experienceLevel) {
            double recipeDiffculty = calculateTotalDifficulty();
            double returnValue;
            if (recipeDiffculty <= 100) returnValue = recipeDiffculty;
            else returnValue = Math.exp(0.8 * Math.log(recipeDiffculty)) + 100;
            return (returnValue / (1 + 0.02 * experienceLevel));
        }

        protected double calculateTotalDifficulty() {
            double returnValue = getItemPunishDifficulty(resultSlot.getStack(0)); // notice that the arg of resultSlot.getStack() is pointless
            for (int slotCount = 0; slotCount < input.size(); slotCount++) {
                ItemStack stack = input.getStack(slotCount);
                returnValue += getItemDifficulty(stack);
            }
            if (returnValue <= 0) return 0;
            return returnValue;
        }

        private double getItemDifficulty(ItemStack stack) {
            if (stack.isEmpty()) return 0;
            return SandekRegistries.ITEM_DIFFICULTY.getOrDefault(stack.getItem(), 25.0d);
        }

        private double getItemPunishDifficulty(ItemStack stack) {
            if (stack.isEmpty()) return 0;
            return SandekRegistries.ITEM_PUNISH_DIFFICULTY.getOrDefault(stack.getItem(), 0d);
        }
    }
}
