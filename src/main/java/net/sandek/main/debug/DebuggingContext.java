package net.sandek.main.debug;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.sandek.component.SandekComponentTypes;
import net.sandek.component.type.SandekFoodComponents;
import net.sandek.component.type.SandekNutritionComponents;
import net.sandek.main.Sandek;

public class DebuggingContext {
    private static final Item DEBUG_CAPSULE = Registry.register(Registries.ITEM, Identifier.of(Sandek.ID, "debug_capsule"), new DebugCapsuleItem(new Item.Settings().maxCount(64).rarity(Rarity.EPIC).food(SandekFoodComponents.DEBUG_CAPSULE).component(SandekComponentTypes.NUTRITION, SandekNutritionComponents.DEBUG_CAPSULE).fireproof()));

    public static void init() {}
}
