package net.sandek.item.property;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.sandek.main.Sandek;
import net.sandek.main.registry.SandekRegistries;

public class GemXpRewards {
    public static boolean canConvert(Item gem) {
        return SandekRegistries.GEM_XP_REWARD.containsKey(gem);
    }

    public static int get(Item gem) {
        return SandekRegistries.GEM_XP_REWARD.get(gem);
    }

    private static void register(TagKey<Item> items, int xp) {
        for (RegistryEntry<Item> registryEntry : Registries.ITEM.iterateEntries(items)) register(registryEntry.value(), xp);
    }

    private static void register(Item item, int xp) {
        if (!item.getDefaultStack().isIn(ConventionalItemTags.GEMS)) Sandek.LOGGER.warn("Attempted to register a non-gem item: {}", item);
        SandekRegistries.register(SandekRegistries.GEM_XP_REWARD, item, xp, () -> false);
    }

    public static void unload() {
        SandekRegistries.GEM_XP_REWARD.clear();
    }

    public static void load() {
        register(ConventionalItemTags.AMETHYST_GEMS, 10);
        register(ConventionalItemTags.DIAMOND_GEMS, 500);
        register(ConventionalItemTags.LAPIS_GEMS, 25);
        register(ConventionalItemTags.EMERALD_GEMS, 250);
        register(ConventionalItemTags.PRISMARINE_GEMS, 5);
        register(ConventionalItemTags.QUARTZ_GEMS, 50);
    }
}
