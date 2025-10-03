package net.sandek.crafting;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;

public class CraftingFinishedFunctions {
    public static void register() {

    }

    public static void init() {}

    static {

    }

    public interface OnCraftFunction {
        void apply(PlayerEntity player, RecipeInputInventory inputInventory, CraftingResultInventory resultInventory);
    }
}
