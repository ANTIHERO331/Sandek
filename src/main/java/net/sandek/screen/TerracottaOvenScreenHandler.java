package net.sandek.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandlerContext;

public class TerracottaOvenScreenHandler extends AbstractLeveledFurnaceScreenHandler {
    public TerracottaOvenScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(SandekScreenHandlerTypes.TERRACOTTA_OVEN, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, playerInventory);
    }

    public TerracottaOvenScreenHandler(int syncId, int furnaceLevel, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate data) {
        super(SandekScreenHandlerTypes.TERRACOTTA_OVEN, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, furnaceLevel, playerInventory, inventory, data);
    }
}
