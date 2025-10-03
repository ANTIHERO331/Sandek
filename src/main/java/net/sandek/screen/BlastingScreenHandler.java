package net.sandek.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.PropertyDelegate;

public class BlastingScreenHandler extends AbstractLeveledFurnaceScreenHandler {
    public BlastingScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(SandekScreenHandlerTypes.BLASTER, RecipeType.BLASTING, RecipeBookCategory.BLAST_FURNACE, syncId, playerInventory);
    }

    public BlastingScreenHandler(int syncId, int furnaceLevel, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate data) {
        super(SandekScreenHandlerTypes.BLASTER, RecipeType.BLASTING, RecipeBookCategory.BLAST_FURNACE, syncId, furnaceLevel, playerInventory, inventory, data);
    }
}
