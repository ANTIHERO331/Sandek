package net.sandek.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.FurnaceFuelSlot;
import net.minecraft.screen.slot.Slot;

public class OvenScreenHandler extends AbstractLeveledFurnaceScreenHandler {
    public OvenScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(SandekScreenHandlerTypes.OVEN, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, playerInventory);
    }

    public OvenScreenHandler(int syncId, int furnaceLevel, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate data) {
        super(SandekScreenHandlerTypes.OVEN, RecipeType.SMELTING, RecipeBookCategory.FURNACE, syncId, furnaceLevel, playerInventory, inventory, data);
        this.slots.set(0, new Slot(inventory, 0, 56, 17) {
            @Override
            public boolean canInsert(ItemStack stack) {
                if (stack.getItem() instanceof BlockItem) return false;
                return super.canInsert(stack);
            }
        });
    }
}
