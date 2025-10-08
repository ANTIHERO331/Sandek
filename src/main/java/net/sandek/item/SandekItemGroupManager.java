package net.sandek.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

import static net.minecraft.item.Items.*;
import static net.sandek.item.SandekItems.*;

public class SandekItemGroupManager {
    public static void init() {}

    static {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(e -> {
            e.addAfter(GOLD_BLOCK, SILVER_BLOCK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(e -> {
            e.addAfter(DEEPSLATE_COPPER_ORE, SILVER_ORE);
            e.addAfter(SILVER_ORE, DEEPSLATE_SILVER_ORE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(e -> {
            e.addBefore(APPLE, WHEAT_SEEDS);
            e.addAfter(WHEAT_SEEDS, PUMPKIN_SEEDS);
            e.addAfter(PUMPKIN_SEEDS, COCOA_BEANS);
            e.addAfter(COCOA_BEANS, EGG);
            e.addAfter(EGG, SUGAR);
            e.addAfter(MELON_SLICE, GLISTERING_MELON_SLICE);
            e.addBefore(ROTTEN_FLESH, BROWN_MUSHROOM);
            e.addAfter(BROWN_MUSHROOM, RED_MUSHROOM);

            e.addBefore(MUSHROOM_STEM, WILD_GARNISH);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(e -> {
            e.addAfter(RAW_COPPER, RAW_SILVER);
            e.addAfter(IRON_NUGGET, COPPER_NUGGET);
            e.addAfter(COPPER_NUGGET, SILVER_NUGGET);
            e.addAfter(COPPER_INGOT, SILVER_INGOT);
            e.addAfter(STRING, SINEW);
        });
    }
}
