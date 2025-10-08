package net.sandek.component.type;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PotionItem;
import net.minecraft.registry.Registries;
import net.sandek.component.NutritionComponent;
import net.sandek.component.SandekComponentTypes;
import net.sandek.item.SandekItems;
import net.sandek.main.Sandek;

import static net.minecraft.item.Items.*;

public class VanillaFoodNutritions {
    public static void init() {}

    public static NutritionComponent getNutritions(ItemStack stack) {
        return stack.getOrDefault(SandekComponentTypes.NUTRITION, null);
    }

    public static void add(Item item, float water, int vitamin, int cellulose, int protein, int sugar) {
        add(item, new NutritionComponent(water, vitamin, cellulose, protein, sugar));
    }

    private static void add(Item item, NutritionComponent foodNutritions) {
        if (Registries.ITEM.getId(item).getNamespace().equals(Sandek.ID)) {
            Sandek.LOGGER.info("Attempted to add nutrition component for a non vanilla item: {}", item);
            return;
        }
        DefaultItemComponentEvents.MODIFY.register(
                context -> context.modify(item,
                        builder -> builder.add(SandekComponentTypes.NUTRITION, foodNutritions)
                )
        );
    }

    public static void addMeat(Item item, int protein) {
        add(item, 0, 2, 0, protein, 0);
    }

    public static void addFruit(Item item, float water, int vitamin, int cellulose, int sugar) {
        add(item, water, vitamin, cellulose, 0, sugar);
    }

    public static void addVegetable(Item item, float water, int vitamin, int cellulose, int protein, int sugar) {
        add(item, water, vitamin, cellulose, protein, sugar);
    }

    public static void addWater(Item item, float water) {
        add(item, 0, 0, 0, 0, 0);
    }

    static {
        addFruit(APPLE, 1.6f, 20, 8, 10);
        add(BAKED_POTATO, 0.3f, 4, 16, 12, 0);
        addMeat(BEEF, 80);
        add(BEETROOT, 1.2f, 30, 10, 0, 30);
        add(BEETROOT_SOUP, 3.6f, 90, 30, 0, 90);
        add(BREAD, 0, 0, 8, 0, 8);
        add(CARROT, 0.8f, 24, 10, 0, 2);
        addMeat(CHICKEN, 80);
        addFruit(CHORUS_FRUIT, 2.0f, 0, 40, 20);
        add(SandekItems.MILK_BOWL, 1.3f, 0, 0, 80, 0);
        addWater(SandekItems.WATER_BOWL, 3.333f);

        Registries.ITEM.forEach(item -> {
            if (item instanceof PotionItem) addWater(item, 3.333f);
        });
    }
}
