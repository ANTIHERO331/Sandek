package net.sandek.main.init;

import com.google.common.collect.Lists;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sandek.main.registry.SandekRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.minecraft.item.Items.*;
import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.*;
import static net.minecraft.item.Items.COAL;

public class StackLimit {
    private static final List<String> IGNORED_MODS = Lists.newArrayList("sandek");

    public static int query(@Nullable Item item) {
        if (item == null) return 0;

        if (SandekRegistries.STACK_LIMIT.containsKey(item) && !isItemIgnored(item)) return SandekRegistries.STACK_LIMIT.get(item);
        if (isItemIgnored(item) || item.getMaxCount() == 1) return item.getMaxCount();
        return 16;
    }

    public static void ignore(String namespace) {
        IGNORED_MODS.add(namespace);
    }

    public static void put(Item item, int maxCount) {
        if (isItemIgnored(item)) return;

        if (SandekRegistries.STACK_LIMIT.containsKey(item)) SandekRegistries.STACK_LIMIT.replace(item, maxCount);
        else SandekRegistries.STACK_LIMIT.put(item, maxCount);
    }

    public static void put(TagKey<Item> tag, int maxCount) {
        if (isNamespaceIgnored(tag.id())) return;

        for (RegistryEntry<Item> itemEntry : Registries.ITEM.iterateEntries(tag)) {
            put(itemEntry.value(), maxCount);
        }
    }

    private static boolean isItemIgnored(Item item) {
        return isNamespaceIgnored(Registries.ITEM.getId(item));
    }

    private static boolean isNamespaceIgnored(Identifier id) {
        return IGNORED_MODS.contains(id.getNamespace());
    }

//    public static void bootstrap() {
//        SandekRegistries.STACK_LIMIT.forEach((item, integer) ->
//                DefaultItemComponentEvents.MODIFY.register(context ->
//                        context.modify(item, builder ->
//                                builder.add(DataComponentTypes.MAX_STACK_SIZE, integer))));
//    }

    public static void unload() {
        SandekRegistries.STACK_LIMIT.clear();
    }

    public static void load() {
        for (Item item : Registries.ITEM) {
            if (item instanceof BlockItem blockItem) {
                Block block = blockItem.getBlock();
                switch (block) {
                    case RailBlock railBlock -> put(item, 16);
                    case SaplingBlock saplingBlock -> put(item, 16);
                    case TallFlowerBlock tallFlowerBlock -> put(item, 32);
                    case TallPlantBlock tallPlantBlock -> put(item, 32);
                    case FlowerBlock flowerBlock -> put(item, 64);
                    case LeavesBlock leavesBlock -> put(item, 16);
                    case SignBlock signBlock -> put(item, 32);
                    case StairsBlock stairsBlock -> put(item, 8);
                    case SlabBlock slabBlock -> put(item, 8);
                    case CarpetBlock carpetBlock -> put(item, 32);
                    case PressurePlateBlock pressurePlateBlock -> put(item, 32);
                    case WallBlock wallBlock -> put(item, 8);
                    case AnvilBlock anvilBlock -> put(item, 1);
                    case FenceBlock fenceBlock -> put(item, 8);
                    case TorchBlock torchBlock -> put(item, 16);
                    default -> put(item, 4);
                }

                String translationKey = block.getTranslationKey();
                if (translationKey.contains("wool")) put(item, 8);
                else if (translationKey.contains("planks")) put(item, 8);
            }
        }

        put(LADDER, 16);
        put(SNOW, 32);
        put(MELON_CROPS, 8);
        put(FRUIT_FOODS, 16);
        put(COAL, 16);
        put(CHARCOAL, 16);
        put(GEMS, 32);
        put(RODS, 16);
        put(WOODEN_RODS, 32);
        put(SEEDS, 64);
        put(WHEAT, 32);
        put(BREAD, 16);
        put(POTATO, 32);
        put(PAINTING, 32);
        put(PAPER, 64);
        put(ConventionalItemTags.BRICKS, 8);
        put(SLIME_BALLS, 32);
        put(CAKE, 8);
        put(NUGGETS, 64);
        put(GLASS_BOTTLE, 8);
        put(INGOTS, 8);
        put(CHAINS, 32);
        put(BUCKETS, 8);
        put(RAW_MATERIALS, 8);
        put(STORAGE_BLOCKS, 4);
        put(DUSTS, 64);
        put(BLAZE_POWDER, 64);
        put(GUNPOWDERS, 64);
        put(SCAFFOLDING, 32);
        put(SHORT_GRASS, 32);
        put(TALL_GRASS, 32);
        put(SEAGRASS, 32);
        put(FERN, 32);
        put(LARGE_FERN, 32);
        put(SUGAR, 64);
        put(SUGAR_CANE, 16);
        put(GLASS_PANES, 32);
        put(IRON_BARS, 32);
        put(COCOA_BEANS, 64);
        put(BAMBOO, 16);
        put(SWEET_BERRIES, 16);
        put(BROWN_MUSHROOM, 16);
        put(RED_MUSHROOM, 16);
        put(BUCKETS, 1);
        put(EXPERIENCE_BOTTLE, 8);
        put(DRAGON_BREATH, 8);
    }
}
