package net.sandek.api;

import net.sandek.crafting.CraftingHandler;
import net.sandek.entity.player.SandekNutritionManager;

public interface PlayerDataAccessor {
    SandekNutritionManager getNutritionManager();

    CraftingHandler getCraftingHandler();
}
