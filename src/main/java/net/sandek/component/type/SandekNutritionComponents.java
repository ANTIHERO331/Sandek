package net.sandek.component.type;

import net.sandek.component.NutritionComponent;

public class SandekNutritionComponents {
    public static final NutritionComponent DEBUG_CAPSULE = NutritionComponent.builder().water(300).vitamin(160).cellulose(160).protein(160).build();
    public static final NutritionComponent LETTUCE = NutritionComponent.builder().water(0.016f).build();
    public static final NutritionComponent WILD_GARNISH = NutritionComponent.builder().water(0.2f).vitamin(1).cellulose(2).build();
    public static final NutritionComponent CHEESE = NutritionComponent.builder().protein(48).build();
    public static final NutritionComponent RAW_BONE_STEW = NutritionComponent.builder().water(3.333f).vitamin(10).cellulose(12).protein(15).build();
    public static final NutritionComponent BONE_STEW = NutritionComponent.builder().water(2.0f).vitamin(20).cellulose(24).protein(30).build();

    public static void init() {}
}
