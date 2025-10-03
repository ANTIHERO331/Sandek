package net.sandek.component.type;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Items;

public class SandekFoodComponents {
    public static final FoodComponent SALAD = builder(1, 1).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent MILK_BOWL = builder(0, 1).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent CHEESE = builder(0, 4).build();

    public static void init() {}

    public static FoodComponent.Builder builder(int nutrition, float saturation) {
        return new FoodComponent.Builder().nutrition(nutrition).saturationModifier(getSaturationModifier(saturation, nutrition));
    }

    private static float getSaturationModifier(float saturation, int food) {
        return saturation / (Math.max(1, food) * 2);
    }
}
