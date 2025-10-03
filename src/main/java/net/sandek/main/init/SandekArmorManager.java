package net.sandek.main.init;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

import java.util.List;
import java.util.Map;

import static net.minecraft.item.Items.*;
import static net.sandek.item.SandekItems.*;

public class SandekArmorManager {
    public static final Map<Item, ArmorProperty> ARMOR_PROPERTIES = Maps.newHashMap();

    static {
        register(LEATHER_HELMET, 0.08);
        register(LEATHER_CHESTPLATE, 0.08);
        register(LEATHER_LEGGINGS, 0.08);
        register(LEATHER_BOOTS, 0.08);

        register(OXIDIZED_COPPER_HELMET, 0.15);
        register(OXIDIZED_COPPER_CHESTPLATE, 0.15);
        register(OXIDIZED_COPPER_LEGGINGS, 0.15);
        register(OXIDIZED_COPPER_BOOTS, 0.15);

        register(COPPER_HELMET, 0.25);
        register(COPPER_CHESTPLATE, 0.25);
        register(COPPER_LEGGINGS, 0.25);
        register(COPPER_BOOTS, 0.25);

        register(SILVER_HELMET, 0.25);
        register(SILVER_CHESTPLATE, 0.25);
        register(SILVER_LEGGINGS, 0.25);
        register(SILVER_BOOTS, 0.25);

        register(GOLDEN_HELMET, 0.25);
        register(GOLDEN_CHESTPLATE, 0.25);
        register(GOLDEN_LEGGINGS, 0.25);
        register(GOLDEN_BOOTS, 0.25);

        register(RUSTED_IRON_HELMET, 0.28);
        register(RUSTED_IRON_CHESTPLATE, 0.28);
        register(RUSTED_IRON_LEGGINGS, 0.28);
        register(RUSTED_IRON_BOOTS, 0.28);

        register(IRON_HELMET, 0.35);
        register(IRON_CHESTPLATE, 0.35);
        register(IRON_LEGGINGS, 0.35);
        register(IRON_BOOTS, 0.35);

//        register(MITHRIL_HELMET, 0.4);
//        register(MITHRIL_CHESTPLATE, 0.4);
//        register(MITHRIL_LEGGINGS, 0.4);
//        register(MITHRIL_BOOTS, 0.4);

        register(NETHERITE_HELMET, 0.5);
        register(NETHERITE_CHESTPLATE, 0.5);
        register(NETHERITE_LEGGINGS, 0.5);
        register(NETHERITE_BOOTS, 0.5);

        register(TURTLE_HELMET, 0.3);
    }

    public static void register(Item item, double baseProtection) {
        if (!(item instanceof ArmorItem armorItem)) {
            Sandek.LOGGER.warn("Attempted to register armor properties for non armor item: {}", item.toString());
            return;
        }
        register(armorItem, baseProtection);
    }

    public static void register(ArmorItem item, double baseProtection) {
        register(item, baseProtection, item.getMaterial().value().toughness());
    }

    public static void register(ArmorItem item, double baseProtection, double toughness) {
        register(item, baseProtection, toughness, item.getMaterial().value().knockbackResistance());
    }

    public static void register(ArmorItem item, double baseProtection, double toughness, double knockbackResistance) {
        List<AttributeModifiersComponent.Entry> modifiers =
                Lists.newArrayList(item.getComponents().getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT).modifiers());
        AttributeModifiersComponent.Builder builder = AttributeModifiersComponent.builder();
        ArmorItem.Type type = item.getType();
        var id = Identifier.ofVanilla("armor." + type.getName());
        var slot = AttributeModifierSlot.forEquipmentSlot(type.getEquipmentSlot());
        double multipliedProtection = baseProtection * multiplyProtection(item.getType());

        ARMOR_PROPERTIES.put(item, new ArmorProperty(multipliedProtection, toughness, knockbackResistance));
        builder.add(EntityAttributes.GENERIC_ARMOR, new EntityAttributeModifier(id, multipliedProtection, EntityAttributeModifier.Operation.ADD_VALUE), slot);
        builder.add(EntityAttributes.GENERIC_ARMOR_TOUGHNESS, new EntityAttributeModifier(id, toughness, EntityAttributeModifier.Operation.ADD_VALUE), slot);
        if (knockbackResistance > 0) {
            builder.add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, new EntityAttributeModifier(id, knockbackResistance, EntityAttributeModifier.Operation.ADD_VALUE), slot);
        }

        for (AttributeModifiersComponent.Entry entry : modifiers) {
            builder.add(entry.attribute(), entry.modifier(), entry.slot());
        }

        register(item, builder.build());
    }

    public static void register(ArmorItem item, AttributeModifiersComponent armorComponent) {
        DefaultItemComponentEvents.MODIFY.register(context ->
                context.modify(item, builder ->
                        builder.add(DataComponentTypes.ATTRIBUTE_MODIFIERS, armorComponent)));
    }

    private static double multiplyProtection(ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> 5;
            case CHESTPLATE -> 8;
            case LEGGINGS -> 7;
            case BOOTS -> 4;
            case BODY -> 6;
            case null -> throw new IllegalArgumentException("Armor type could not be null");
        };
    }

    public static void bootstrap() {
    }

    public record ArmorProperty(double armor, double armorToughness, double knockbackResistance) {}
}
