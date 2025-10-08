package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.sandek.item.SandekItems;
import net.sandek.tags.SandekItemTags;

import java.util.concurrent.CompletableFuture;

import static net.sandek.item.SandekItems.*;

class SandekItemTagGen extends FabricTagProvider<Item> {
    public SandekItemTagGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.ITEM, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
//        getOrCreateTagBuilder(SandekItemTags.FLINT_TOOLBENCH)
//                .add(OAK_FLINT_TOOLBENCH)
//                .add(SPRUCE_FLINT_TOOLBENCH)
//                .add(BIRCH_FLINT_TOOLBENCH)
//                .add(JUNGLE_FLINT_TOOLBENCH)
//                .add(ACACIA_FLINT_TOOLBENCH)
//                .add(CHERRY_FLINT_TOOLBENCH)
//                .add(DARK_OAK_FLINT_TOOLBENCH)
//                .add(MANGROVE_FLINT_TOOLBENCH)
//                .add(CRIMSON_FLINT_TOOLBENCH)
//                .add(WARPED_FLINT_TOOLBENCH);
//        getOrCreateTagBuilder(SandekItemTags.OBSIDIAN_TOOLBENCH)
//                .add(OAK_OBSIDIAN_TOOLBENCH)
//                .add(SPRUCE_OBSIDIAN_TOOLBENCH)
//                .add(BIRCH_OBSIDIAN_TOOLBENCH)
//                .add(JUNGLE_OBSIDIAN_TOOLBENCH)
//                .add(ACACIA_OBSIDIAN_TOOLBENCH)
//                .add(CHERRY_OBSIDIAN_TOOLBENCH)
//                .add(DARK_OAK_OBSIDIAN_TOOLBENCH)
//                .add(MANGROVE_OBSIDIAN_TOOLBENCH)
//                .add(CRIMSON_OBSIDIAN_TOOLBENCH)
//                .add(WARPED_OBSIDIAN_TOOLBENCH);
//        getOrCreateTagBuilder(SandekItemTags.COPPER_CRAFTING_TABLE)
//                .add(OAK_COPPER_CRAFTING_TABLE)
//                .add(SPRUCE_COPPER_CRAFTING_TABLE)
//                .add(BIRCH_COPPER_CRAFTING_TABLE)
//                .add(JUNGLE_COPPER_CRAFTING_TABLE)
//                .add(ACACIA_COPPER_CRAFTING_TABLE)
//                .add(CHERRY_COPPER_CRAFTING_TABLE)
//                .add(DARK_OAK_COPPER_CRAFTING_TABLE)
//                .add(MANGROVE_COPPER_CRAFTING_TABLE)
//                .add(CRIMSON_COPPER_CRAFTING_TABLE)
//                .add(WARPED_COPPER_CRAFTING_TABLE);
//        getOrCreateTagBuilder(SandekItemTags.SILVER_CRAFTING_TABLE)
//                .add(OAK_SILVER_CRAFTING_TABLE)
//                .add(SPRUCE_SILVER_CRAFTING_TABLE)
//                .add(BIRCH_SILVER_CRAFTING_TABLE)
//                .add(JUNGLE_SILVER_CRAFTING_TABLE)
//                .add(ACACIA_SILVER_CRAFTING_TABLE)
//                .add(CHERRY_SILVER_CRAFTING_TABLE)
//                .add(DARK_OAK_SILVER_CRAFTING_TABLE)
//                .add(MANGROVE_SILVER_CRAFTING_TABLE)
//                .add(CRIMSON_SILVER_CRAFTING_TABLE)
//                .add(WARPED_SILVER_CRAFTING_TABLE);
//        getOrCreateTagBuilder(SandekItemTags.GOLDEN_CRAFTING_TABLE)
//                .add(OAK_GOLDEN_CRAFTING_TABLE)
//                .add(SPRUCE_GOLDEN_CRAFTING_TABLE)
//                .add(BIRCH_GOLDEN_CRAFTING_TABLE)
//                .add(JUNGLE_GOLDEN_CRAFTING_TABLE)
//                .add(ACACIA_GOLDEN_CRAFTING_TABLE)
//                .add(CHERRY_GOLDEN_CRAFTING_TABLE)
//                .add(DARK_OAK_GOLDEN_CRAFTING_TABLE)
//                .add(MANGROVE_GOLDEN_CRAFTING_TABLE)
//                .add(CRIMSON_GOLDEN_CRAFTING_TABLE)
//                .add(WARPED_GOLDEN_CRAFTING_TABLE);
//        getOrCreateTagBuilder(SandekItemTags.IRON_CRAFTING_TABLE)
//                .add(OAK_IRON_CRAFTING_TABLE)
//                .add(SPRUCE_IRON_CRAFTING_TABLE)
//                .add(BIRCH_IRON_CRAFTING_TABLE)
//                .add(JUNGLE_IRON_CRAFTING_TABLE)
//                .add(ACACIA_IRON_CRAFTING_TABLE)
//                .add(CHERRY_IRON_CRAFTING_TABLE)
//                .add(DARK_OAK_IRON_CRAFTING_TABLE)
//                .add(MANGROVE_IRON_CRAFTING_TABLE)
//                .add(CRIMSON_IRON_CRAFTING_TABLE)
//                .add(WARPED_IRON_CRAFTING_TABLE);
//
//        Registries.ITEM.forEach(item -> {
//            if (Registries.ITEM.getId(item).getNamespace().equals(Identifier.DEFAULT_NAMESPACE)) return;
//            switch (item) {
//                case AxeItem axeItem -> getOrCreateTagBuilder(ItemTags.AXES).add(item);
//                case PickaxeItem pickaxeItem -> getOrCreateTagBuilder(ItemTags.PICKAXES).add(item);
//                case SwordItem swordItem -> getOrCreateTagBuilder(ItemTags.SWORDS).add(item);
//                case ShovelItem shovelItem -> getOrCreateTagBuilder(ItemTags.SHOVELS).add(item);
//                case HoeItem hoeItem -> getOrCreateTagBuilder(ItemTags.HOES).add(item);
//                default -> {}
//            }
//        });

        getOrCreateTagBuilder(SandekItemTags.WILD_GARNISH_FOODS)
                .add(LETTUCE)
                .add(Items.DANDELION);
    }
}
