package net.sandek.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandlerContext;

public class SmokerScreenHandler extends AbstractLeveledFurnaceScreenHandler {
    public SmokerScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(SandekScreenHandlerTypes.SMOKER, RecipeType.SMOKING, RecipeBookCategory.SMOKER, syncId, playerInventory);
    }

    public SmokerScreenHandler(int syncId, int furnaceLevel, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate data) {
        super(SandekScreenHandlerTypes.SMOKER, RecipeType.SMOKING, RecipeBookCategory.SMOKER, syncId, furnaceLevel, playerInventory, inventory, data);
    }
}
