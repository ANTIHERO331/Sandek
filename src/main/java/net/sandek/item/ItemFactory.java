package net.sandek.item;

import net.minecraft.block.Block;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.sandek.component.NutritionComponent;
import net.sandek.component.SandekComponentTypes;
import net.sandek.item.armor.ExtraArmorMaterials;
import net.sandek.item.tool.*;

import java.util.function.Consumer;
import java.util.function.UnaryOperator;

public class ItemFactory {
    public static Item createNormal(int maxCount) {
        return new Item(new Item.Settings().maxCount(maxCount));
    }

    public static Item createWith(int maxCount, Consumer<Item.Settings> settingFunction) {
        Item.Settings settings = new Item.Settings().maxCount(maxCount);
        settingFunction.accept(settings);
        return new Item(settings);
    }

    public static Item createWithBlock(Block block) {
        return createWithBlock(4, block);
    }

    public static Item createWithBlock(int maxCount, Block block) {
        return new BlockItem(block, new Item.Settings().maxCount(maxCount));
    }

    public static Item createFood(int maxCount, FoodComponent foodComponent, NutritionComponent foodNutrition) {
        return createWith(maxCount, settings -> settings.food(foodComponent).component(SandekComponentTypes.NUTRITION, foodNutrition));
    }

    public static SwordItem createSword(ToolMaterial material) {
        return new SwordItem(material, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(material, 2, -2.4F)));
    }

    public static PickaxeItem createPickaxe(ToolMaterial material) {
        return new PickaxeItem(material, new Item.Settings().attributeModifiers(PickaxeItem.createAttributeModifiers(material, 3, -2.8F)));
    }

    public static AxeItem createAxe(ToolMaterial material) {
        return new AxeItem(material, new Item.Settings().attributeModifiers(AxeItem.createAttributeModifiers(material, 3, -3.2F)));
    }

    public static ShovelItem createShovel(ToolMaterial material) {
        return new ShovelItem(material, new Item.Settings().attributeModifiers(ShovelItem.createAttributeModifiers(material, 1, -3.0F)));
    }

    public static HoeItem createHoe(ToolMaterial material) {
        return new HoeItem(material, new Item.Settings().attributeModifiers(HoeItem.createAttributeModifiers(material, 2, -3.0F)));
    }

    public static HatchetItem createHatchet(ToolMaterial material) {
        return new HatchetItem(material, new Item.Settings().attributeModifiers(HatchetItem.createAttributeModifiers(material, 1, -1.4f)));
    }

    public static MattockItem createMattock(ToolMaterial material) {
        return new MattockItem(material, new Item.Settings().attributeModifiers(MattockItem.createAttributeModifiers(material, 4, -3.0f)));
    }

    public static ScytheItem createScythe(ToolMaterial material) {
        return new ScytheItem(material, new Item.Settings().attributeModifiers(ScytheItem.createAttributeModifiers(material, 2, -2.6f)));
    }

    public static BattleaxeItem createBattleaxe(ToolMaterial material) {
        return new BattleaxeItem(material, new Item.Settings().attributeModifiers(BattleaxeItem.createAttributeModifiers(material, 4, -3.4f)));
    }

    public static DaggerItem createDagger(ToolMaterial material) {
        return new DaggerItem(material, new Item.Settings().attributeModifiers(DaggerItem.createAttributeModifiers(material, 1, -1.0f)));
    }

    public static HammerItem createHammer(ToolMaterial material) {
        return new HammerItem(material, new Item.Settings().attributeModifiers(HammerItem.createAttributeModifiers(material, 5, -3.1f)));
    }

    public static KnifeItem createKnife(ToolMaterial material) {
        return new KnifeItem(material, new Item.Settings().attributeModifiers(KnifeItem.createAttributeModifiers(material, 1, 0.0f)));
    }

    public static ArmorItem createHelmet(RegistryEntry<ArmorMaterial> material) {
        return new ArmorItem(material, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(ExtraArmorMaterials.DurabilityMultipliers.get(material))));
    }

    public static ArmorItem createChestplate(RegistryEntry<ArmorMaterial> material) {
        return new ArmorItem(material, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(ExtraArmorMaterials.DurabilityMultipliers.get(material))));
    }

    public static ArmorItem createLeggings(RegistryEntry<ArmorMaterial> material) {
        return new ArmorItem(material, ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(ExtraArmorMaterials.DurabilityMultipliers.get(material))));
    }

    public static ArmorItem createBoots(RegistryEntry<ArmorMaterial> material) {
        return new ArmorItem(material, ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(ExtraArmorMaterials.DurabilityMultipliers.get(material))));
    }

    public static ShearsToolItem createShears(ToolMaterial material) {
        return createShears(material, settings -> settings);
    }

    public static ShearsToolItem createShears(ToolMaterial material, UnaryOperator<Item.Settings> settingFunction) {
        return new ShearsToolItem(material, settingFunction.apply(new Item.Settings().maxDamage(material.getDurability() * 2)));
    }
}
