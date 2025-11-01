package net.sandek.api;

import net.sandek.crafting.CraftingHandler;
import net.sandek.entity.player.PlayerPropertyManager;
import net.sandek.entity.player.NutritionManager;

public interface PlayerDataAccessor {
    NutritionManager getNutritionManager();

    CraftingHandler getCraftingHandler();

    PlayerPropertyManager getPropertyManager();
}
