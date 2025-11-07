package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.sandek.block.CraftingTableBlock;
import net.sandek.block.entity.OvenBlockEntity;
import net.sandek.entity.effect.SandekStatusEffects;
import net.sandek.item.SandekItems;
import net.sandek.item.armor.ExtraArmorMaterials;
import net.sandek.item.tool.*;
import net.sandek.main.Sandek;
import net.sandek.screen.TickedCraftingScreenHandler;
import net.sandek.world.SandekGameRules;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import static java.util.Collections.nCopies;

class SandekENLanguageGen extends FabricLanguageProvider {
    public SandekENLanguageGen(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        addBlockItem(translationBuilder, SandekItems.SILVER_ORE, "Silver Ore");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_SILVER_ORE, "Deepslate Silver Ore");
        addBlockItem(translationBuilder, SandekItems.MITHRIL_ORE, "Mithril Ore");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_MITHRIL_ORE, "Deepslate Mithril Ore");
        addBlockItem(translationBuilder, SandekItems.SILVER_BLOCK, "Silver Block");
        addBlockItem(translationBuilder, SandekItems.STEEL_BLOCK, "Steel Block");
        addBlockItem(translationBuilder, SandekItems.MITHRIL_BLOCK, "Mithril Block");
        addBlockItem(translationBuilder, SandekItems.RAW_SILVER_BLOCK, "Raw Silver Block");
        addBlockItem(translationBuilder, SandekItems.RAW_MITHRIL_BLOCK, "Raw Mithril Block");
        addBlockItem(translationBuilder, SandekItems.OAK_FLINT_TOOLBENCH, "Oak Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_FLINT_TOOLBENCH, "Spruce Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.BIRCH_FLINT_TOOLBENCH, "Birch Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_FLINT_TOOLBENCH, "Jungle Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.ACACIA_FLINT_TOOLBENCH, "Acacia Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.CHERRY_FLINT_TOOLBENCH, "Cherry Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_FLINT_TOOLBENCH, "Dark Oak Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_FLINT_TOOLBENCH, "Mangrove Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_FLINT_TOOLBENCH, "Crimson Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.WARPED_FLINT_TOOLBENCH, "Warped Flint Toolbench");
        addBlockItem(translationBuilder, SandekItems.OAK_OBSIDIAN_TOOLBENCH, "Oak Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_OBSIDIAN_TOOLBENCH, "Spruce Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.BIRCH_OBSIDIAN_TOOLBENCH, "Birch Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_OBSIDIAN_TOOLBENCH, "Jungle Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.ACACIA_OBSIDIAN_TOOLBENCH, "Acacia Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.CHERRY_OBSIDIAN_TOOLBENCH, "Cherry Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_OBSIDIAN_TOOLBENCH, "Dark Oak Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_OBSIDIAN_TOOLBENCH, "Mangrove Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_OBSIDIAN_TOOLBENCH, "Crimson Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.WARPED_OBSIDIAN_TOOLBENCH, "Warped Obsidian Toolbench");
        addBlockItem(translationBuilder, SandekItems.OAK_COPPER_CRAFTING_TABLE, "Oak Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_COPPER_CRAFTING_TABLE, "Spruce Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.BIRCH_COPPER_CRAFTING_TABLE, "Birch Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_COPPER_CRAFTING_TABLE, "Jungle Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.ACACIA_COPPER_CRAFTING_TABLE, "Acacia Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CHERRY_COPPER_CRAFTING_TABLE, "Cherry Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_COPPER_CRAFTING_TABLE, "Dark Oak Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_COPPER_CRAFTING_TABLE, "Mangrove Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_COPPER_CRAFTING_TABLE, "Crimson Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.WARPED_COPPER_CRAFTING_TABLE, "Warped Copper Crafting Table");
        addBlockItem(translationBuilder, SandekItems.OAK_SILVER_CRAFTING_TABLE, "Oak Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_SILVER_CRAFTING_TABLE, "Spruce Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.BIRCH_SILVER_CRAFTING_TABLE, "Birch Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_SILVER_CRAFTING_TABLE, "Jungle Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.ACACIA_SILVER_CRAFTING_TABLE, "Acacia Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CHERRY_SILVER_CRAFTING_TABLE, "Cherry Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_SILVER_CRAFTING_TABLE, "Dark Oak Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_SILVER_CRAFTING_TABLE, "Mangrove Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_SILVER_CRAFTING_TABLE, "Crimson Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.WARPED_SILVER_CRAFTING_TABLE, "Warped Silver Crafting Table");
        addBlockItem(translationBuilder, SandekItems.OAK_GOLDEN_CRAFTING_TABLE, "Oak Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_GOLDEN_CRAFTING_TABLE, "Spruce Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.BIRCH_GOLDEN_CRAFTING_TABLE, "Birch Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_GOLDEN_CRAFTING_TABLE, "Jungle Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.ACACIA_GOLDEN_CRAFTING_TABLE, "Acacia Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CHERRY_GOLDEN_CRAFTING_TABLE, "Cherry Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_GOLDEN_CRAFTING_TABLE, "Dark Oak Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_GOLDEN_CRAFTING_TABLE, "Mangrove Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_GOLDEN_CRAFTING_TABLE, "Crimson Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.WARPED_GOLDEN_CRAFTING_TABLE, "Warped Golden Crafting Table");
        addBlockItem(translationBuilder, SandekItems.OAK_IRON_CRAFTING_TABLE, "Oak Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_IRON_CRAFTING_TABLE, "Spruce Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.BIRCH_IRON_CRAFTING_TABLE, "Birch Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_IRON_CRAFTING_TABLE, "Jungle Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.ACACIA_IRON_CRAFTING_TABLE, "Acacia Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CHERRY_IRON_CRAFTING_TABLE, "Cherry Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_IRON_CRAFTING_TABLE, "Dark Oak Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_IRON_CRAFTING_TABLE, "Mangrove Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_IRON_CRAFTING_TABLE, "Crimson Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.WARPED_IRON_CRAFTING_TABLE, "Warped Iron Crafting Table");
        addBlockItem(translationBuilder, SandekItems.CLAY_OVEN, "Clay Oven");
        addBlockItem(translationBuilder, SandekItems.TERRACOTTA_OVEN, "Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.WHITE_TERRACOTTA_OVEN, "White Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.ORANGE_TERRACOTTA_OVEN, "Orange Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.MAGENTA_TERRACOTTA_OVEN, "Magenta Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.LIGHT_BLUE_TERRACOTTA_OVEN, "Light Blue Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.YELLOW_TERRACOTTA_OVEN, "Yellow Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.LIME_TERRACOTTA_OVEN, "Lime Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.PINK_TERRACOTTA_OVEN, "Pink Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.GRAY_TERRACOTTA_OVEN, "Gray Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.LIGHT_GRAY_TERRACOTTA_OVEN, "Light Gray Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.CYAN_TERRACOTTA_OVEN, "Cyan Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.PURPLE_TERRACOTTA_OVEN, "Purple Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.BLUE_TERRACOTTA_OVEN, "Blue Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.BROWN_TERRACOTTA_OVEN, "Brown Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.GREEN_TERRACOTTA_OVEN, "Green Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.RED_TERRACOTTA_OVEN, "Red Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.BLACK_TERRACOTTA_OVEN, "Black Terracotta Oven");
        addBlockItem(translationBuilder, SandekItems.SANDSTONE_FURNACE, "Sandstone Furnace");
        addBlockItem(translationBuilder, SandekItems.RED_SANDSTONE_FURNACE, "Red Sandstone Furnace");
        addBlockItem(translationBuilder, SandekItems.SMOKER, "Smoker");
        addBlockItem(translationBuilder, SandekItems.STONE_FURNACE, "Stone Furnace");
        addBlockItem(translationBuilder, SandekItems.GRANITE_FURNACE, "Granite Furnace");
        addBlockItem(translationBuilder, SandekItems.DIORITE_FURNACE, "Diorite Furnace");
        addBlockItem(translationBuilder, SandekItems.ANDESITE_FURNACE, "Andesite Furnace");
        addBlockItem(translationBuilder, SandekItems.NETHERRACK_FURNACE, "Netherrack Furnace");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_FURNACE, "Deepslate Furnace");
        translationBuilder.add(CraftingTableBlock.METAL_BONUS_TOOLTIP.getString(), "+20% Crafting Speed");
        translationBuilder.add(TickedCraftingScreenHandler.LOW_LEVEL_HINT.getString(), "Needs higher level of crafting table");
        translationBuilder.add(TickedCraftingScreenHandler.CRAFTING_TABLE_REQUIRY_HINT.getString(), "Needs crafting table");
        translationBuilder.add(OvenBlockEntity.CONTAINER_NAME.getString(), "Oven");
        translationBuilder.add("tooltip.sandek.axe.critical_multiplier", "Increases Critical Mutiplier");
        translationBuilder.add("tooltip.sandek.battleaxe.critical_multiplier", "Increases Critical Mutiplier");
        translationBuilder.add("tooltip.sandek.hammer.critical_multiplier", "Increases Critical Mutiplier");
        translationBuilder.add("container.sandek.heat_level_too_high", "Heat level too high");
        translationBuilder.add("container.sandek.heat_level_too_low", "Heat level too low");
        translationBuilder.add("sandek.nutrition.water", "+%s Water");
        translationBuilder.add("sandek.nutrition.vitamin", "+%s Vitamin");
        translationBuilder.add("sandek.nutrition.cellulose", "+%s Cellulose");
        translationBuilder.add("sandek.nutrition.protein", "+%s Protein");
        translationBuilder.add("sandek.nutrition.sugar", "+%s Sugar");
        translationBuilder.add(SandekGameRules.ITEM_USE_COOLDOWN.getTranslationKey(), "Item Using Cooldown");
        translationBuilder.add(SandekGameRules.CONSUMING_COOLDOWN.getTranslationKey(), "Consuming Cooldown");
        translationBuilder.add("crafting.sandek.progress_hint", "§7Hold [Shift] for more info");
        translationBuilder.add("crafting.sandek.progress_hint_detailed", "§7Hold [§fShift§7] for more info");
        translationBuilder.add("crafting.sandek.progress", "§Progress: ");
        translationBuilder.add("crafting.sandek.current_ticks", "§Current: §f%s Ticks");
        translationBuilder.add("crafting.sandek.total_ticks", "§8Total: §f%s Ticks");
        translationBuilder.add("tooltip.minecraft.experience_bottle", "§7Gives §f200§7 xp on craft or throw");
        for (int i = 1; i < 10; i++) {
            translationBuilder.add("tooltip.sandek.furnace_level_hint" + i, "Furnace Level " + getRomanNumber(i));
        }
        for (int i = 1; i < 10; i++) {
            translationBuilder.add("tooltip.sandek.crafting_level_hint" + i, "Crafting Table Level " + getRomanNumber(i));
        }
        translationBuilder.add("item.silver_armor.special_effect", "Decreases damage from undead monster");
        translationBuilder.add("campfire.fuel_too_much", "Added too much fuels");
        translationBuilder.add("bed.block_not_safe", "Noises of neaby block awakened you");

        translationBuilder.add(SandekItems.FLINT_SHARD, "Flint Shard");
        translationBuilder.add(SandekItems.OBSIDIAN_SHARD, "Obsidian Shard");
        translationBuilder.add(SandekItems.EMERALD_SHARD, "Emerald Shard");
        translationBuilder.add(SandekItems.DIAMOND_SHARD, "Diamond Shard");
        translationBuilder.add(SandekItems.QUARTZ_SHARD, "Quartz Shard");
        translationBuilder.add(SandekItems.SINEW, "Sinew");
        translationBuilder.add(SandekItems.COPPER_NUGGET, "Copper Nugget");
        translationBuilder.add(SandekItems.SILVER_INGOT, "Silver Ingot");
        translationBuilder.add(SandekItems.SILVER_NUGGET, "Silver Nugget");
        translationBuilder.add(SandekItems.STEEL_INGOT, "Steel Ingot");
        translationBuilder.add(SandekItems.STEEL_NUGGET, "Steel Nugget");
        translationBuilder.add(SandekItems.MITHRIL_INGOT, "Mithril Ingot");
        translationBuilder.add(SandekItems.MITHRIL_NUGGET, "Mithril Nugget");
        translationBuilder.add(SandekItems.NETHERITE_NUGGET, "Netherite Nugget");
        translationBuilder.add(SandekItems.RAW_SILVER, "Raw Silver");
        translationBuilder.add(SandekItems.RAW_MITHRIL, "Raw Mithril");
        translationBuilder.add(SandekItems.MANURE, "Manure");
        translationBuilder.add(SandekItems.LETTUCE, "Lettuce");
        translationBuilder.add(SandekItems.WILD_GARNISH, "Wild Garnish");
        translationBuilder.add(SandekItems.MILK_BOWL, "Milk Bowl");
        translationBuilder.add(SandekItems.WATER_BOWL, "Water Bowl");
        translationBuilder.add(SandekItems.CHEESE, "Cheese");
        translationBuilder.add(SandekItems.RAW_BONE_STEW, "Raw Bone Stew");
        translationBuilder.add(SandekItems.BONE_STEW, "Cooked Bone Stew");

        Registries.ITEM.forEach(item -> {
            if (Objects.equals(Registries.ITEM.getId(item).getNamespace(), Sandek.ID)) {
                if (item instanceof ToolItem toolItem) {
                    translationBuilder.add(item.getTranslationKey(), mergeToolItemTranslation(toolItem));
                }
                if (item instanceof ArmorItem armorItem) {
                    translationBuilder.add(item.getTranslationKey(), mergeArmorItemTranslation(armorItem));
                }
            }
        });
        translationBuilder.add(SandekItems.COPPER_SHEARS, "Copper Shears");
        translationBuilder.add(SandekItems.SILVER_SHEARS, "Silver Shears");
        translationBuilder.add(SandekItems.GOLDEN_SHEARS, "Golden Shears");
        translationBuilder.add(SandekItems.IRON_SHEARS, "Iron Shears");
        translationBuilder.add(SandekItems.STEEL_SHEARS, "Steel Shears");
        translationBuilder.add(SandekItems.MITHRIL_SHEARS, "Mithril Shears");
        translationBuilder.add(SandekItems.NETHERITE_SHEARS, "Netherite Shears");
        translationBuilder.add("difficulty.enabled.desc.1", "Difficulty setting is Enabled");
        translationBuilder.add("difficulty.enabled.desc.2", "Command is allowed, you can change difficulty. But to ensure fluent game experience, changing it is still not encouraged.");
        translationBuilder.add("difficulty.disabled.desc.1", "Difficulty setting is Disabled");
        translationBuilder.add("difficulty.disabled.desc.2", "You didn't allow command. To change difficulty, you may need a external program, but it is not encouraged.");
        translationBuilder.add("tooltip.sandek.nutrition_overview", "Food Nutrition");
        translationBuilder.add("gui.sandek.tooltip.nutrition.head", "Nutrition Stats");
        translationBuilder.add("gui.sandek.tooltip.nutrition.water", "Water: %s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.vitamin", "Vitamin: %s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.cellulose", "Cellulose: %s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.protein", "Protein: %s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.glycemia", "Glycemia: %s / %s");
        for (int i = 1; i < 20; i++) {
            translationBuilder.add("item.sandek.tooltip.harvest_level." + i, "Harvest Level " + getRomanNumber(i));
        }
        translationBuilder.add(SandekStatusEffects.HYPERGLYCEMIA.value(), "Hyperglycemia");
        translationBuilder.add(SandekStatusEffects.DEHYDRATION.value(), "Dehydration");
    }

    public String mergeArmorItemTranslation(ArmorItem armorItem) {
        StringBuilder builder = new StringBuilder();
        String s1 = getArmorMaterialTranslation(armorItem.getMaterial());
        String s2 = getArmorTypeTranslation(armorItem);
        if (Objects.equals(s1, "")) return "";
        builder.append(s1);
        builder.append(" ");
        builder.append(s2);

        return builder.toString();
    }

    public String mergeToolItemTranslation(ToolItem toolItem) {
        StringBuilder builder = new StringBuilder();
        ToolMaterial material = toolItem.getMaterial();
        String s1 = getMaterialTranslation(material);
        String s2 = getToolTypeTranslation(toolItem);
        if (Objects.equals(s1, "")) return "";
        builder.append(s1);
        builder.append(" ");
        builder.append(s2);

        return builder.toString();
    }

    public String getToolTypeTranslation(ToolItem item) {
        return switch (item) {
            case KnifeItem tool -> "Knife";
            case DaggerItem tool -> "Dagger";
            case SwordItem tool -> "Sword";
            case HammerItem tool -> "Hammer";
            case PickaxeItem tool -> "Pickaxe";
            case BattleaxeItem tool -> "Battleaxe";
            case HatchetItem tool -> "Hatchet";
            case AxeItem tool -> "Axe";
            case ShovelItem tool -> "Shovel";
            case MattockItem tool -> "Mattock";
            case HoeItem tool -> "Hoe";
            case ScytheItem tool -> "Scythe";
            default -> "";
        };
    }

    public String getArmorTypeTranslation(ArmorItem item) {
        return switch (item.getType()) {
            case HELMET -> "Helmet";
            case CHESTPLATE -> "Chestplate";
            case LEGGINGS -> "Leggings";
            case BOOTS -> "Boots";
            case BODY -> "Drape";
        };
    }

    public String getMaterialTranslation(ToolMaterial material) {
        return switch (material) {
            case ToolMaterials.IRON -> "Iron";
            case ToolMaterials.GOLD -> "Gold";
            case ToolMaterials.NETHERITE -> "Netherite";
            case ExtraToolMaterials.FLINT -> "Flint";
            case ExtraToolMaterials.OBSIDIAN -> "Obsidian";
            case ExtraToolMaterials.OXIDIZED_COPPER -> "Oxidized Copper";
            case ExtraToolMaterials.COPPER -> "Copper";
            case ExtraToolMaterials.SILVER -> "Silver";
            case ExtraToolMaterials.RUSTED_IRON -> "Rusted Iron";
            case ExtraToolMaterials.STEEL -> "Steel";
            case ExtraToolMaterials.MITHRIL -> "Mithril";
            default -> "";
        };
    }

    public String getArmorMaterialTranslation(RegistryEntry<ArmorMaterial> materialEntry) {
        if (materialEntry == ArmorMaterials.LEATHER) return "Leather";
        else if (materialEntry == ArmorMaterials.IRON) return "Iron";
        else if (materialEntry == ArmorMaterials.GOLD) return "Golden";
        else if (materialEntry == ArmorMaterials.NETHERITE) return "Netherite";
        else if (materialEntry == ExtraArmorMaterials.OXIDIZED_COPPER) return "Oxidized Copper";
        else if (materialEntry == ExtraArmorMaterials.COPPER) return "Copper";
        else if (materialEntry == ExtraArmorMaterials.SILVER) return "Silver";
        else if (materialEntry == ExtraArmorMaterials.RUSTED_IRON) return "Rusted Iron";
        else if (materialEntry == ExtraArmorMaterials.STEEL) return "Steel";
        else if (materialEntry == ExtraArmorMaterials.MITHRIL) return "Mithril";
        else return "";
    }

    public void addBlockItem(TranslationBuilder translationBuilder, Item item, String lang) {
        if (!(item instanceof BlockItem)) return;
        translationBuilder.add(Util.createTranslationKey("block", Registries.ITEM.getId(item)), lang);
        translationBuilder.add(Util.createTranslationKey("item", Registries.ITEM.getId(item)), lang);
    }

    public String getRomanNumber(int number) {
        return String.join("", nCopies(number, "I"))
                .replace("IIIII", "V")
                .replace("IIII", "IV")
                .replace("VV", "X")
                .replace("VIV", "IX")
                .replace("XXXXX", "L")
                .replace("XXXX", "XL")
                .replace("LL", "C")
                .replace("LXL", "XC")
                .replace("CCCCC", "D")
                .replace("CCCC", "CD")
                .replace("DD", "M")
                .replace("DCD", "CM");
    }
}
