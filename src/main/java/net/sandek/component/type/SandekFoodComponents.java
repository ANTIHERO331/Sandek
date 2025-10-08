package net.sandek.component.type;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.sandek.item.SandekItems;

public class SandekFoodComponents {
    public static final FoodComponent DEBUG_CAPSULE = builder(20, 20).alwaysEdible().snack().statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 5, 255, false, false, true), 1.0f).build();
    public static final FoodComponent WILD_GARNISH = builder(1, 1).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent MILK_BOWL = builder(0, 1).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent CHEESE = builder(0, 4).build();
    public static final FoodComponent BONE_STEW = builder(12, 16).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent RAW_BONE_STEW = builder(5, 8).usingConvertsTo(Items.BOWL).build();
    public static final FoodComponent LETTUCE = builder(1, 0).build();

    public static void init() {}

    public static FoodComponent.Builder builder(int nutrition, float saturation) {
        return new FoodComponent.Builder().nutrition(nutrition).saturationModifier(getSaturationModifier(saturation, nutrition));
    }

    private static float getSaturationModifier(float saturation, int food) {
        return saturation / (Math.max(1, food) * 2);
    }
}
