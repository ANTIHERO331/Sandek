package net.sandek.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.PropertyDelegate;

public class FurnaceScreenHandler extends AbstractLeveledFurnaceScreenHandler {
    public FurnaceScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(SandekScreenHandlerTypes.FURNACE, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, playerInventory);
    }

    public FurnaceScreenHandler(int syncId, int furnaceLevel, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate data) {
        super(SandekScreenHandlerTypes.FURNACE, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, furnaceLevel, playerInventory, inventory, data);
    }
}
