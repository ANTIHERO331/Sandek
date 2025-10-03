package net.sandek.item.fuel;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.sandek.block.CraftingTableBlock;

import static net.minecraft.item.Items.*;
import static net.sandek.item.SandekItems.*;
import static net.minecraft.registry.tag.ItemTags.*;
import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.*;

public class SandekFuels {
    public static void load() {}

    private static void register(TagKey<Item> items, int cookTime) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(items)) {
            register(registryEntry.value(), cookTime);
        }
    }

    private static void register(Item item, int cookTime) {
        FuelRegistry.INSTANCE.add(item, cookTime);
    }

    static {
        register(TORCH, 800);
        register(PAPER, 25);
        register(MAP, 50);
        register(LECTERN_BOOKS, 100);
        register(ENCHANTED_BOOK, 100);
        register(MANURE, 100);
        register(BEDS, 200);
        register(LAVA_BUCKETS, 3200);
        register(BLAZE_POWDER, 800);
        Registries.ITEM.forEach(item -> {
            if (item instanceof BlockItem blockItem && blockItem.getBlock() instanceof CraftingTableBlock) register(item, 300);
        });
    }
}
