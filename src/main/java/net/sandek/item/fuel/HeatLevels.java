package net.sandek.item.fuel;

import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.sandek.main.Sandek;
import net.sandek.main.registry.SandekRegistries;

import static net.minecraft.item.Items.*;
import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.*;

public class HeatLevels {
    public static int get(Item item) {
        if (!AbstractFurnaceBlockEntity.canUseAsFuel(item.getDefaultStack())) return 0;
        return SandekRegistries.HEAT_LEVEL.getOrDefault(item, 1);
    }

    public static void register(TagKey<Item> items, int heatLevel) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(items)) {
            register(registryEntry.value(), heatLevel);
        }
    }

    public static void register(Item item, int heatLevel) {
        if (!AbstractFurnaceBlockEntity.canUseAsFuel(item.getDefaultStack())) {
            Sandek.LOGGER.warn("Item {} is not a fuel, please register fuel for it first", item);
        } else SandekRegistries.register(SandekRegistries.HEAT_LEVEL, item, heatLevel);
    }

    public static void unload() {
        SandekRegistries.HEAT_LEVEL.clear();
    }

    public static void load() {
        register(Items.COAL, 2);
        register(COAL_BLOCK, 2);
        register(BLAZE_POWDER, 2);
        register(LAVA_BUCKETS, 3);
        register(BLAZE_RODS, 4);
    }
}
