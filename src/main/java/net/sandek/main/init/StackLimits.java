package net.sandek.main.init;

import com.google.common.collect.Lists;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sandek.main.registry.SandekRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.minecraft.item.Items.*;
import static net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.*;
import static net.minecraft.item.Items.COAL;

public class StackLimits {
    private static final List<String> IGNORED_MODS = Lists.newArrayList("sandek");

    public static int get(@Nullable Item item) {
        if (item == null) return 0;

        if (SandekRegistries.STACK_LIMIT.containsKey(item) && !isItemIgnored(item)) return SandekRegistries.STACK_LIMIT.get(item);
        if (isItemIgnored(item) || item.getMaxCount() == 1) return item.getMaxCount();
        return 16;
    }

    public static void ignore(String namespace) {
        IGNORED_MODS.add(namespace);
    }

    public static void add(Item item, int maxCount) {
        if (isItemIgnored(item)) return;

        if (SandekRegistries.STACK_LIMIT.containsKey(item)) SandekRegistries.STACK_LIMIT.replace(item, maxCount);
        else SandekRegistries.STACK_LIMIT.put(item, maxCount);
    }

    public static void add(TagKey<Item> tag, int maxCount) {
        if (isNamespaceIgnored(tag.id())) return;

        for (RegistryEntry<Item> itemEntry : Registries.ITEM.iterateEntries(tag)) {
            add(itemEntry.value(), maxCount);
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
                    case RailBlock railBlock -> add(item, 16);
                    case SaplingBlock saplingBlock -> add(item, 16);
                    case TallFlowerBlock tallFlowerBlock -> add(item, 32);
                    case TallPlantBlock tallPlantBlock -> add(item, 32);
                    case FlowerBlock flowerBlock -> add(item, 64);
                    case LeavesBlock leavesBlock -> add(item, 16);
                    case SignBlock signBlock -> add(item, 32);
                    case StairsBlock stairsBlock -> add(item, 8);
                    case SlabBlock slabBlock -> add(item, 8);
                    case CarpetBlock carpetBlock -> add(item, 32);
                    case PressurePlateBlock pressurePlateBlock -> add(item, 32);
                    case WallBlock wallBlock -> add(item, 8);
                    case AnvilBlock anvilBlock -> add(item, 1);
                    case FenceBlock fenceBlock -> add(item, 8);
                    case TorchBlock torchBlock -> add(item, 16);
                    default -> add(item, 4);
                }

                String translationKey = block.getTranslationKey();
                if (translationKey.contains("wool")) add(item, 8);
                else if (translationKey.contains("planks")) add(item, 8);
            }
        }

        add(LADDER, 16);
        add(SNOW, 32);
        add(MELON_CROPS, 8);
        add(FRUIT_FOODS, 16);
        add(COAL, 16);
        add(CHARCOAL, 16);
        add(GEMS, 32);
        add(RODS, 16);
        add(WOODEN_RODS, 32);
        add(SEEDS, 64);
        add(WHEAT, 32);
        add(BREAD, 16);
        add(POTATO, 32);
        add(PAINTING, 32);
        add(PAPER, 64);
        add(ConventionalItemTags.BRICKS, 8);
        add(SLIME_BALLS, 32);
        add(CAKE, 8);
        add(NUGGETS, 64);
        add(GLASS_BOTTLE, 8);
        add(INGOTS, 8);
        add(CHAINS, 32);
        add(BUCKETS, 8);
        add(RAW_MATERIALS, 8);
        add(STORAGE_BLOCKS, 4);
        add(DUSTS, 64);
        add(BLAZE_POWDER, 64);
        add(GUNPOWDERS, 64);
        add(SCAFFOLDING, 32);
        add(SHORT_GRASS, 32);
        add(TALL_GRASS, 32);
        add(SEAGRASS, 32);
        add(FERN, 32);
        add(LARGE_FERN, 32);
        add(SUGAR, 64);
        add(SUGAR_CANE, 16);
        add(GLASS_PANES, 32);
        add(IRON_BARS, 32);
        add(COCOA_BEANS, 64);
        add(BAMBOO, 16);
        add(SWEET_BERRIES, 16);
        add(BROWN_MUSHROOM, 16);
        add(RED_MUSHROOM, 16);
        add(BUCKETS, 1);
        add(EXPERIENCE_BOTTLE, 8);
        add(DRAGON_BREATH, 8);
    }
}
