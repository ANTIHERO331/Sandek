package net.sandek.item.food;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class VanillaFoodItems {
    /*
     * Modifier calc formula: modifier = trueSaturation / (nutrition * 2)
     * if nutrition = 0, then: modifier = trueSaturation / 2
     */
    public static final FoodComponent WHEAT_SEEDS = builder(0, 1).build();
    public static final FoodComponent PUMPKIN_SEEDS = builder(2, 1).build();
    public static final FoodComponent EGG = builder(3, 1).build();
    public static final FoodComponent BROWN_MUSHROOM = builder(1, 1).build();
    public static final FoodComponent RED_MUSHROOM = builder(1, 1)
            .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 8 * 20, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 120 * 20, 0), 1.0f)
            .build();
    public static final FoodComponent SUGAR = builder(0, 1).build();
    public static final FoodComponent COCOA_BEANS = builder(1, 6).build();
    public static final FoodComponent GLISTERING_MELON_SLICE = builder(1, 8).build();

    private static FoodComponent.Builder builder(int nutrition, float saturation) {
        return new FoodComponent.Builder().nutrition(nutrition).saturationModifier(getSaturationModifier(saturation, nutrition));
    }

    private static float getSaturationModifier(float saturation, int food) {
        return saturation / (Math.max(1, food) * 2);
    }

    private static void add(Item item, FoodComponent foodComponent) {
        Identifier identifier = Registries.ITEM.getId(item);
        if (!identifier.getNamespace().equals(Identifier.DEFAULT_NAMESPACE))
            Sandek.LOGGER.info("Attempted to override nutrition component for non-vanilla item: {}", item);
        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(item, builder -> builder.add(DataComponentTypes.FOOD, foodComponent)));
    }

    public static void init() {}

    static {
        add(Items.WHEAT_SEEDS, WHEAT_SEEDS);
        add(Items.PUMPKIN_SEEDS, PUMPKIN_SEEDS);
        add(Items.EGG, EGG);
        add(Items.BROWN_MUSHROOM, BROWN_MUSHROOM);
        add(Items.RED_MUSHROOM, RED_MUSHROOM);
        add(Items.SUGAR, SUGAR);
        add(Items.COCOA_BEANS, COCOA_BEANS);
        add(Items.GLISTERING_MELON_SLICE, GLISTERING_MELON_SLICE);
    }
}
