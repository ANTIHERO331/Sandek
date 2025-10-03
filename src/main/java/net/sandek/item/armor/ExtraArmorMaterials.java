package net.sandek.item.armor;

import com.google.common.collect.Maps;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.sandek.item.SandekItems;
import net.sandek.main.Sandek;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static net.minecraft.item.ArmorMaterials.*;

public class ExtraArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> OXIDIZED_COPPER = register("oxidized_copper", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 6, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC, 0.0f, 0.0f, Ingredient::empty);
    public static final RegistryEntry<ArmorMaterial> COPPER = register("copper", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 12, SoundEvents.ITEM_ARMOR_EQUIP_GOLD, 0.0f, 0.0f, () -> Ingredient.ofItems(SandekItems.COPPER_NUGGET));
    public static final RegistryEntry<ArmorMaterial> SILVER = register("silver", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 20, SoundEvents.ITEM_ARMOR_EQUIP_GOLD, 0.0f, 0.0f, () -> Ingredient.ofItems(SandekItems.SILVER_NUGGET));
    public static final RegistryEntry<ArmorMaterial> RUSTED_IRON = register("rusted_iron", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 4, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0f, 0.0f, Ingredient::empty);
    public static final RegistryEntry<ArmorMaterial> STEEL = register("steel", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 7, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0f, 0.12f, () -> Ingredient.ofItems(Items.IRON_NUGGET));
    public static final RegistryEntry<ArmorMaterial> MITHRIL = register("mithril", Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 0);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC, 1.0f, 0.2f, () -> Ingredient.ofItems(SandekItems.MITHRIL_NUGGET));

    private static RegistryEntry<ArmorMaterial> register(
            String id,
            EnumMap<ArmorItem.Type, Integer> defense,
            int enchantability,
            RegistryEntry<SoundEvent> equipSound,
            float toughness,
            float knockbackResistance,
            Supplier<Ingredient> repairIngredient
    ) {
        List<ArmorMaterial.Layer> list = List.of(new ArmorMaterial.Layer(Identifier.of(Sandek.ID, id)));
        return register(id, defense, enchantability, equipSound, toughness, knockbackResistance, repairIngredient, list);
    }

    private static RegistryEntry<ArmorMaterial> register(
            String id,
            EnumMap<ArmorItem.Type, Integer> defense,
            int enchantability,
            RegistryEntry<SoundEvent> equipSound,
            float toughness,
            float knockbackResistance,
            Supplier<Ingredient> repairIngredient,
            List<ArmorMaterial.Layer> layers
    ) {
        EnumMap<ArmorItem.Type, Integer> enumMap = new EnumMap<>(ArmorItem.Type.class);

        for (ArmorItem.Type type : ArmorItem.Type.values()) {
            enumMap.put(type, defense.get(type));
        }

        return Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of(Sandek.ID, id),
                new ArmorMaterial(enumMap, enchantability, equipSound, repairIngredient, layers, toughness, knockbackResistance)
        );
    }

    public static class DurabilityMultipliers {
        private static final Map<RegistryEntry<ArmorMaterial>, Integer> DURABILITY_MULTIPLIER = Maps.newHashMap();

        public static int get(RegistryEntry<ArmorMaterial> material) {
            return DURABILITY_MULTIPLIER.get(material);
        }

        public static void add(RegistryEntry<ArmorMaterial> material, int multiplier) {
            DURABILITY_MULTIPLIER.put(material, multiplier);
        }

        static {
            add(LEATHER, 2);
            add(OXIDIZED_COPPER, 3);
            add(TURTLE, 4);
            add(CHAIN, 8);
            add(COPPER, 8);
            add(SILVER, 8);
            add(GOLD, 8);
            add(RUSTED_IRON, 6);
            add(IRON, 16);
            add(STEEL, 32);
            add(DIAMOND, 64);
            add(MITHRIL, 128);
            add(NETHERITE, 256);
        }
    }
}
