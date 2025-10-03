package net.sandek.screen;

import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.screen.*;
import net.minecraft.screen.slot.FurnaceFuelSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.sandek.block.entity.AbstractLeveledFurnaceBlockEntity;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.main.Sandek;

public abstract class AbstractLeveledFurnaceScreenHandler extends AbstractFurnaceScreenHandler {
    public static final MutableText HEAT_LEVEL_TOO_HIGH = Text.translatable(Util.createTranslationKey("container", Identifier.of(Sandek.ID, "heat_level_too_high"))).formatted(Formatting.GOLD);
    public static final MutableText HEAT_LEVEL_TOO_LOW = Text.translatable(Util.createTranslationKey("container", Identifier.of(Sandek.ID, "heat_level_too_low"))).formatted(Formatting.RED);
    public final RecipeManager.MatchGetter<SingleStackRecipeInput, ? extends AbstractCookingRecipe> matchGetter;
    private final RecipeType<? extends AbstractCookingRecipe> recipeType;
    protected final PlayerEntity player;
    private final int furnaceLevel;

    protected AbstractLeveledFurnaceScreenHandler(ScreenHandlerType<?> type,
                                                  RecipeType<? extends AbstractCookingRecipe> recipeType,
                                                  RecipeBookCategory category,
                                                  int syncId,
                                                  PlayerInventory playerInventory) {
        this(type, recipeType, category, syncId, -1, playerInventory, new SimpleInventory(3), new ArrayPropertyDelegate(4));
    }

    protected AbstractLeveledFurnaceScreenHandler(ScreenHandlerType<?> type,
                                                  RecipeType<? extends AbstractCookingRecipe> recipeType,
                                                  RecipeBookCategory category,
                                                  int syncId,
                                                  int furnaceLevel,
                                                  PlayerInventory playerInventory,
                                                  Inventory inventory,
                                                  PropertyDelegate data) {
        super(type, recipeType, category, syncId, playerInventory, inventory, data);
        this.recipeType = recipeType;
        this.player = playerInventory.player;
        this.matchGetter = RecipeManager.createCachedMatchGetter(recipeType);
        this.furnaceLevel = furnaceLevel;
    }

    @Override
    public boolean matches(RecipeEntry<AbstractCookingRecipe> recipe) {
        return super.matches(recipe);
    }

    @Override
    public boolean canInsertIntoSlot(Slot slot) {
        return super.canInsertIntoSlot(slot);
    }

    @Override
    public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
        if (slot != null && slot.getIndex() == 1) {
            if (!isFuel(stack)) return false;
        }

        return super.canInsertIntoSlot(stack, slot);
    }

    public RecipeEntry<?> getRecipe(ItemStack stack) {
        return this.world.getRecipeManager().getFirstMatch(this.recipeType, new SingleStackRecipeInput(stack), this.world).orElse(null);
    }

    @Override
    public boolean isFuel(ItemStack itemStack) {
        int heatLevel = HeatLevels.get(itemStack.getItem());
        return AbstractLeveledFurnaceBlockEntity.canUseAsFuel(itemStack) && heatLevel != 0 && heatLevel <= getFurnaceLevel();
    }

    public int getFurnaceLevel() {
        return furnaceLevel;
    }
}
