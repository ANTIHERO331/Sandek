package net.sandek.screen;

import net.minecraft.screen.PropertyDelegate;

public class CraftingDataDelegate implements PropertyDelegate {
    public static final int CRAFTING_FLAG_INDEX = 0;
    public static final int CRAFTING_TABLE_LEVEL_INDEX = 1;
    public static final int CURRENT_RECIPE_LEVEL_INDEX = 2;
    public static final int TOTAL_CRAFTING_TICKS_INDEX = 3;
    private boolean tempCraftingFlag;
    private int tempCraftingTableLevel;
    private int tempCurrentRecipeLevel;
    private int tempTotalCraftingTicks;

    @Override
    public int get(int index) {
        return switch (index) {
            case CRAFTING_FLAG_INDEX -> tempCraftingFlag ? 1 : 0;
            case CRAFTING_TABLE_LEVEL_INDEX -> tempCraftingTableLevel;
            case CURRENT_RECIPE_LEVEL_INDEX -> tempCurrentRecipeLevel;
            case TOTAL_CRAFTING_TICKS_INDEX -> tempTotalCraftingTicks;
            default -> 0;
        };
    }

    @Override
    public void set(int index, int value) {
        switch (index) {
            case CRAFTING_FLAG_INDEX -> tempCraftingFlag = value == 1;
            case CRAFTING_TABLE_LEVEL_INDEX -> tempCraftingTableLevel = value;
            case CURRENT_RECIPE_LEVEL_INDEX -> tempCurrentRecipeLevel = value;
            case TOTAL_CRAFTING_TICKS_INDEX -> tempTotalCraftingTicks = value;
        }
    }

    @Override
    public int size() {
        return 4;
    }
}
