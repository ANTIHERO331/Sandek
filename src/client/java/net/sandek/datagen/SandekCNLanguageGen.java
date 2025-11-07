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

import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

class SandekCNLanguageGen extends FabricLanguageProvider {
    public SandekCNLanguageGen(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, "zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        addBlockItem(translationBuilder, SandekItems.SILVER_ORE, "银矿石");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_SILVER_ORE, "深板岩银矿石");
        addBlockItem(translationBuilder, SandekItems.MITHRIL_ORE, "秘银矿石");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_MITHRIL_ORE, "深板岩秘银矿石");
        addBlockItem(translationBuilder, SandekItems.SILVER_BLOCK, "银块");
        addBlockItem(translationBuilder, SandekItems.STEEL_BLOCK, "钢块");
        addBlockItem(translationBuilder, SandekItems.MITHRIL_BLOCK, "秘银块");
        addBlockItem(translationBuilder, SandekItems.RAW_SILVER_BLOCK, "粗银块");
        addBlockItem(translationBuilder, SandekItems.RAW_MITHRIL_BLOCK, "粗秘银块");
        addBlockItem(translationBuilder, SandekItems.OAK_FLINT_TOOLBENCH, "橡木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_FLINT_TOOLBENCH, "云杉木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_FLINT_TOOLBENCH, "白桦木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_FLINT_TOOLBENCH, "丛林木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_FLINT_TOOLBENCH, "金合欢木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_FLINT_TOOLBENCH, "樱花木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_FLINT_TOOLBENCH, "深色橡木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_FLINT_TOOLBENCH, "红树木燧石工具台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_FLINT_TOOLBENCH, "绯红菌燧石工具台");
        addBlockItem(translationBuilder, SandekItems.WARPED_FLINT_TOOLBENCH, "诡异菌燧石工具台");
        addBlockItem(translationBuilder, SandekItems.OAK_OBSIDIAN_TOOLBENCH, "橡木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_OBSIDIAN_TOOLBENCH, "云杉木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_OBSIDIAN_TOOLBENCH, "白桦木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_OBSIDIAN_TOOLBENCH, "丛林木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_OBSIDIAN_TOOLBENCH, "金合欢木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_OBSIDIAN_TOOLBENCH, "樱花木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_OBSIDIAN_TOOLBENCH, "深色橡木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_OBSIDIAN_TOOLBENCH, "红树木黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_OBSIDIAN_TOOLBENCH, "绯红菌黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.WARPED_OBSIDIAN_TOOLBENCH, "诡异菌黑曜石工具台");
        addBlockItem(translationBuilder, SandekItems.OAK_COPPER_CRAFTING_TABLE, "铜橡木工作台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_COPPER_CRAFTING_TABLE, "铜云杉木工作台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_COPPER_CRAFTING_TABLE, "铜白桦木工作台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_COPPER_CRAFTING_TABLE, "铜丛林木工作台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_COPPER_CRAFTING_TABLE, "铜金合欢木工作台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_COPPER_CRAFTING_TABLE, "铜樱花木工作台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_COPPER_CRAFTING_TABLE, "铜深色橡木工作台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_COPPER_CRAFTING_TABLE, "铜红树木工作台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_COPPER_CRAFTING_TABLE, "铜绯红菌工作台");
        addBlockItem(translationBuilder, SandekItems.WARPED_COPPER_CRAFTING_TABLE, "铜诡异菌工作台");
        addBlockItem(translationBuilder, SandekItems.OAK_SILVER_CRAFTING_TABLE, "银橡木工作台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_SILVER_CRAFTING_TABLE, "银云杉木工作台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_SILVER_CRAFTING_TABLE, "银白桦木工作台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_SILVER_CRAFTING_TABLE, "银丛林木工作台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_SILVER_CRAFTING_TABLE, "银金合欢木工作台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_SILVER_CRAFTING_TABLE, "银樱花木工作台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_SILVER_CRAFTING_TABLE, "银深色橡木工作台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_SILVER_CRAFTING_TABLE, "银红树木工作台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_SILVER_CRAFTING_TABLE, "银绯红菌工作台");
        addBlockItem(translationBuilder, SandekItems.WARPED_SILVER_CRAFTING_TABLE, "银诡异菌工作台");
        addBlockItem(translationBuilder, SandekItems.OAK_GOLDEN_CRAFTING_TABLE, "金橡木工作台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_GOLDEN_CRAFTING_TABLE, "金云杉木工作台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_GOLDEN_CRAFTING_TABLE, "金白桦木工作台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_GOLDEN_CRAFTING_TABLE, "金丛林木工作台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_GOLDEN_CRAFTING_TABLE, "金金合欢木工作台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_GOLDEN_CRAFTING_TABLE, "金樱花木工作台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_GOLDEN_CRAFTING_TABLE, "金深色橡木工作台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_GOLDEN_CRAFTING_TABLE, "金红树木工作台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_GOLDEN_CRAFTING_TABLE, "金绯红菌工作台");
        addBlockItem(translationBuilder, SandekItems.WARPED_GOLDEN_CRAFTING_TABLE, "金诡异菌工作台");
        addBlockItem(translationBuilder, SandekItems.OAK_IRON_CRAFTING_TABLE, "铁橡木工作台");
        addBlockItem(translationBuilder, SandekItems.SPRUCE_IRON_CRAFTING_TABLE, "铁云杉木工作台");
        addBlockItem(translationBuilder, SandekItems.BIRCH_IRON_CRAFTING_TABLE, "铁白桦木工作台");
        addBlockItem(translationBuilder, SandekItems.JUNGLE_IRON_CRAFTING_TABLE, "铁丛林木工作台");
        addBlockItem(translationBuilder, SandekItems.ACACIA_IRON_CRAFTING_TABLE, "铁金合欢木工作台");
        addBlockItem(translationBuilder, SandekItems.CHERRY_IRON_CRAFTING_TABLE, "铁樱花木工作台");
        addBlockItem(translationBuilder, SandekItems.DARK_OAK_IRON_CRAFTING_TABLE, "铁深色橡木工作台");
        addBlockItem(translationBuilder, SandekItems.MANGROVE_IRON_CRAFTING_TABLE, "铁红树木工作台");
        addBlockItem(translationBuilder, SandekItems.CRIMSON_IRON_CRAFTING_TABLE, "铁绯红菌工作台");
        addBlockItem(translationBuilder, SandekItems.WARPED_IRON_CRAFTING_TABLE, "铁诡异菌工作台");
        addBlockItem(translationBuilder, SandekItems.CLAY_OVEN, "粘土烤箱");
        addBlockItem(translationBuilder, SandekItems.TERRACOTTA_OVEN, "陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.WHITE_TERRACOTTA_OVEN, "白色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.ORANGE_TERRACOTTA_OVEN, "橙色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.MAGENTA_TERRACOTTA_OVEN, "品红色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.LIGHT_BLUE_TERRACOTTA_OVEN, "淡蓝色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.YELLOW_TERRACOTTA_OVEN, "黄色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.LIME_TERRACOTTA_OVEN, "黄绿色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.PINK_TERRACOTTA_OVEN, "粉色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.GRAY_TERRACOTTA_OVEN, "灰色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.LIGHT_GRAY_TERRACOTTA_OVEN, "淡灰色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.CYAN_TERRACOTTA_OVEN, "青色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.PURPLE_TERRACOTTA_OVEN, "紫色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.BLUE_TERRACOTTA_OVEN, "蓝色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.BROWN_TERRACOTTA_OVEN, "棕色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.GREEN_TERRACOTTA_OVEN, "绿色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.RED_TERRACOTTA_OVEN, "红色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.BLACK_TERRACOTTA_OVEN, "黑色陶瓦烤箱");
        addBlockItem(translationBuilder, SandekItems.SANDSTONE_FURNACE, "砂岩熔炉");
        addBlockItem(translationBuilder, SandekItems.RED_SANDSTONE_FURNACE, "红砂岩熔炉");
        addBlockItem(translationBuilder, SandekItems.SMOKER, "烟熏炉");
        addBlockItem(translationBuilder, SandekItems.STONE_FURNACE, "圆石熔炉");
        addBlockItem(translationBuilder, SandekItems.GRANITE_FURNACE, "花岗岩熔炉");
        addBlockItem(translationBuilder, SandekItems.DIORITE_FURNACE, "闪长岩熔炉");
        addBlockItem(translationBuilder, SandekItems.ANDESITE_FURNACE, "安山岩熔炉");
        addBlockItem(translationBuilder, SandekItems.NETHERRACK_FURNACE, "下界岩熔炉");
        addBlockItem(translationBuilder, SandekItems.DEEPSLATE_FURNACE, "深板岩熔炉");
        translationBuilder.add(CraftingTableBlock.METAL_BONUS_TOOLTIP.getString(), "+20% 合成速度");
        translationBuilder.add(TickedCraftingScreenHandler.LOW_LEVEL_HINT.getString(), "需要更高级的工作台");
        translationBuilder.add(TickedCraftingScreenHandler.CRAFTING_TABLE_REQUIRY_HINT.getString(), "需要工作台");
        translationBuilder.add(OvenBlockEntity.CONTAINER_NAME.getString(), "烤箱");
        translationBuilder.add("tooltip.sandek.axe.critical_multiplier", "增加暴击倍率");
        translationBuilder.add("tooltip.sandek.battleaxe.critical_multiplier", "增加暴击倍率");
        translationBuilder.add("tooltip.sandek.hammer.critical_multiplier", "增加暴击倍率");
        translationBuilder.add("container.sandek.heat_level_too_high", "热值过高");
        translationBuilder.add("container.sandek.heat_level_too_low", "热值过低");
        translationBuilder.add("sandek.nutrition.water", "+%s 水");
        translationBuilder.add("sandek.nutrition.vitamin", "+%s 维生素");
        translationBuilder.add("sandek.nutrition.cellulose", "+%s 纤维素");
        translationBuilder.add("sandek.nutrition.protein", "+%s 蛋白质");
        translationBuilder.add("sandek.nutrition.sugar", "+%s 糖");
        translationBuilder.add(SandekGameRules.ITEM_USE_COOLDOWN.getTranslationKey(), "物品使用冷却");
        translationBuilder.add(SandekGameRules.ITEM_USE_COOLDOWN.getTranslationKey() + ".description", "使用物品后再次使用所需要的游戏刻数");
        translationBuilder.add(SandekGameRules.CONSUMING_COOLDOWN.getTranslationKey(), "物品消耗冷却");
        translationBuilder.add(SandekGameRules.CONSUMING_COOLDOWN.getTranslationKey() + ".description", "消耗物品后再次消耗所需要的游戏刻数");
        translationBuilder.add("crafting.sandek.progress_hint", "§7按住 [Shift] 查看详情");
        translationBuilder.add("crafting.sandek.progress_hint_detailed", "§7按住 [§fShift§7] 查看详情");
        translationBuilder.add("crafting.sandek.progress", "§8进度: ");
        translationBuilder.add("crafting.sandek.current_ticks", "§8当前: §r%s 刻");
        translationBuilder.add("crafting.sandek.total_ticks", "§8总耗时: §r%s 刻");
        translationBuilder.add("tooltip.minecraft.experience_bottle", "§7合成或扔出后给予 §f200§7 点经验");
        for (int i = 1; i < 10; i++) {
            translationBuilder.add("tooltip.sandek.furnace_level_hint" + i, "熔炉等级 " + getRomanNumber(i));
        }
        for (int i = 1; i < 10; i++) {
            translationBuilder.add("tooltip.sandek.crafting_level_hint" + i, "工作台等级 " + getRomanNumber(i));
        }
        translationBuilder.add("item.silver_armor.special_effect", "减少来自亡灵的伤害");
        translationBuilder.add("campfire.fuel_too_much", "添加了过多燃料");
        translationBuilder.add("bed.block_not_safe", "方块的动静把你惊醒");

        translationBuilder.add(SandekItems.FLINT_SHARD, "燧石碎片");
        translationBuilder.add(SandekItems.OBSIDIAN_SHARD, "黑曜石碎片");
        translationBuilder.add(SandekItems.EMERALD_SHARD, "绿宝石碎片");
        translationBuilder.add(SandekItems.DIAMOND_SHARD, "钻石碎片");
        translationBuilder.add(SandekItems.QUARTZ_SHARD, "石英碎片");
        translationBuilder.add(SandekItems.SINEW, "皮筋");
        translationBuilder.add(SandekItems.COPPER_NUGGET, "铜粒");
        translationBuilder.add(SandekItems.SILVER_INGOT, "银锭");
        translationBuilder.add(SandekItems.SILVER_NUGGET, "银粒");
        translationBuilder.add(SandekItems.STEEL_INGOT, "钢锭");
        translationBuilder.add(SandekItems.STEEL_NUGGET, "钢粒");
        translationBuilder.add(SandekItems.MITHRIL_INGOT, "秘银锭");
        translationBuilder.add(SandekItems.MITHRIL_NUGGET, "秘银粒");
        translationBuilder.add(SandekItems.NETHERITE_NUGGET, "下界合金粒");
        translationBuilder.add(SandekItems.RAW_SILVER, "粗银");
        translationBuilder.add(SandekItems.RAW_MITHRIL, "粗秘银");
        translationBuilder.add(SandekItems.MANURE, "粪");
        translationBuilder.add(SandekItems.LETTUCE, "野菜");
        translationBuilder.add(SandekItems.WILD_GARNISH, "野味装食");
        translationBuilder.add(SandekItems.MILK_BOWL, "牛奶碗");
        translationBuilder.add(SandekItems.WATER_BOWL, "水碗");
        translationBuilder.add(SandekItems.CHEESE, "奶酪");
        translationBuilder.add(SandekItems.RAW_BONE_STEW, "生骨肉汤");
        translationBuilder.add(SandekItems.BONE_STEW, "熟骨肉汤");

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
        translationBuilder.add(SandekItems.COPPER_SHEARS, "铜剪");
        translationBuilder.add(SandekItems.SILVER_SHEARS, "银剪");
        translationBuilder.add(SandekItems.GOLDEN_SHEARS, "金剪");
        translationBuilder.add(SandekItems.IRON_SHEARS, "铁剪");
        translationBuilder.add(SandekItems.STEEL_SHEARS, "钢剪");
        translationBuilder.add(SandekItems.MITHRIL_SHEARS, "秘银剪");
        translationBuilder.add(SandekItems.NETHERITE_SHEARS, "下界合金剪");
        translationBuilder.add("difficulty.enabled.desc.1", "当前游戏内的难度设置已启用");
        translationBuilder.add("difficulty.enabled.desc.2", "允许命令已开启，你可以更改难度。但为保证连贯的游戏体验，模组不建议更改它。");
        translationBuilder.add("difficulty.disabled.desc.1", "当前游戏内的难度设置已禁用");
        translationBuilder.add("difficulty.disabled.desc.2", "你未开启允许命令。为了更改难度，你可能需要外部软件更改存档数据，但为保证连贯的游戏体验，模组不建议这样做。");
        translationBuilder.add("tooltip.sandek.nutrition_overview", "食物营养");
        translationBuilder.add("gui.sandek.tooltip.nutrition.head", "营养状况");
        translationBuilder.add("gui.sandek.tooltip.nutrition.water", "水分：%s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.vitamin", "维生素：%s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.cellulose", "纤维素：%s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.protein", "蛋白质：%s / %s");
        translationBuilder.add("gui.sandek.tooltip.nutrition.glycemia", "血糖：%s / %s");
        for (int i = 1; i < 20; i++) {
            translationBuilder.add("item.sandek.tooltip.harvest_level." + i, "挖掘等级 " + getRomanNumber(i));
        }
        translationBuilder.add(SandekStatusEffects.HYPERGLYCEMIA.value(), "高血糖");
        translationBuilder.add(SandekStatusEffects.DEHYDRATION.value(), "脱水");
    }

    public String mergeArmorItemTranslation(ArmorItem armorItem) {
        StringBuilder builder = new StringBuilder();
        String s1 = getArmorMaterialTranslation(armorItem.getMaterial());
        String s2 = getArmorTypeTranslation(armorItem);
        if (Objects.equals(s1, "")) return "";
        builder.append(s1);
        builder.append(s2);

        return builder.toString();
    }

    public String mergeToolItemTranslation(ToolItem toolItem) {
        StringBuilder builder = new StringBuilder();
        ToolMaterial material = toolItem.getMaterial();
        String s1 = getToolMaterialTranslation(material);
        String s2 = getToolTypeTranslation(toolItem);
        if (Objects.equals(s1, "")) return "";
        builder.append(s1);
        builder.append(s2);

        return builder.toString();
    }

    public String getToolTypeTranslation(ToolItem item) {
        return switch (item) {
            case KnifeItem tool -> "小刀";
            case DaggerItem tool -> "匕";
            case SwordItem tool -> "剑";
            case HammerItem tool -> "锤";
            case PickaxeItem tool -> "镐";
            case BattleaxeItem tool -> "钺";
            case HatchetItem tool -> "手斧";
            case AxeItem tool -> "斧";
            case ShovelItem tool -> "锹";
            case MattockItem tool -> "鹤嘴锄";
            case HoeItem tool -> "锄";
            case ScytheItem tool -> "镰";
            default -> "";
        };
    }

    public String getArmorTypeTranslation(ArmorItem item) {
        return switch (item.getType()) {
            case HELMET -> "头盔";
            case CHESTPLATE -> "胸甲";
            case LEGGINGS -> "护腿";
            case BOOTS -> "靴子";
            case BODY -> "披挂";
        };
    }

    public String getToolMaterialTranslation(ToolMaterial material) {
        return switch (material) {
            case ToolMaterials.IRON -> "铁";
            case ToolMaterials.GOLD -> "金";
            case ToolMaterials.NETHERITE -> "下界合金";
            case ExtraToolMaterials.FLINT -> "燧石";
            case ExtraToolMaterials.OBSIDIAN -> "黑曜石";
            case ExtraToolMaterials.OXIDIZED_COPPER -> "氧化的铜";
            case ExtraToolMaterials.COPPER -> "铜";
            case ExtraToolMaterials.SILVER -> "银";
            case ExtraToolMaterials.RUSTED_IRON -> "锈铁";
            case ExtraToolMaterials.STEEL -> "钢";
            case ExtraToolMaterials.MITHRIL -> "秘银";
            default -> "";
        };
    }

    public String getArmorMaterialTranslation(RegistryEntry<ArmorMaterial> materialEntry) {
        if (materialEntry == ArmorMaterials.LEATHER) return "皮革";
        else if (materialEntry == ArmorMaterials.IRON) return "铁";
        else if (materialEntry == ArmorMaterials.GOLD) return "金";
        else if (materialEntry == ArmorMaterials.NETHERITE) return "下界合金";
        else if (materialEntry == ExtraArmorMaterials.OXIDIZED_COPPER) return "氧化铜";
        else if (materialEntry == ExtraArmorMaterials.COPPER) return "铜";
        else if (materialEntry == ExtraArmorMaterials.SILVER) return "银";
        else if (materialEntry == ExtraArmorMaterials.RUSTED_IRON) return "锈铁";
        else if (materialEntry == ExtraArmorMaterials.STEEL) return "钢";
        else if (materialEntry == ExtraArmorMaterials.MITHRIL) return "秘银";
        else return "";
    }

    public void addBlockItem(TranslationBuilder translationBuilder, Item item, String lang) {
        if (!(item instanceof BlockItem)) return;
        translationBuilder.add(Util.createTranslationKey("block", Registries.ITEM.getId(item)), lang);
        translationBuilder.add(Util.createTranslationKey("item", Registries.ITEM.getId(item)), lang);
    }

    public String getRomanNumber(int number) {
        return String.join("", Collections.nCopies(number, "I"))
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
