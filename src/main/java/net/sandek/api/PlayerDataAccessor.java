package net.sandek.api;

import net.sandek.crafting.CraftingHandler;
import net.sandek.entity.player.SandekNutritionManager;

public interface PlayerDataAccessor {
    String MAX_HEALTH_KEY = "MaxHealth";

    int sandek$getMaxHealth();

    SandekNutritionManager getNutritionManager();

    CraftingHandler getCraftingHandler();
}
