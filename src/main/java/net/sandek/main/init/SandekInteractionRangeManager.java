package net.sandek.main.init;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2FloatArrayMap;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.sandek.item.tool.*;
import net.sandek.main.Sandek;

import java.util.List;
import java.util.Map;

import static net.minecraft.item.Items.*;

public class SandekInteractionRangeManager {
    public static final Identifier BLOCK_INTERACTION_RANGE_MODIFIER_ID = Identifier.of(Sandek.ID, "block_interaction_range");
    public static final Identifier ENTITY_INTERACTION_RANGE_MODIFIER_ID = Identifier.of(Sandek.ID, "entity_interaction_range");

    // non player entities should use these.
    public static final Object2FloatMap<Item> BLOCK_INTERACTION_RANGE = new Object2FloatArrayMap<>();
    public static final Object2FloatMap<Item> ENTITY_INTERACTION_RANGE = new Object2FloatArrayMap<>();

    public static void register(Item item, float extraReach) {
        register(item, extraReach, extraReach);
    }

    public static void register(Item item, float blockExtraReach, float entityExtraReach) {
        var blockInteractionRangeModifier = new EntityAttributeModifier(BLOCK_INTERACTION_RANGE_MODIFIER_ID, blockExtraReach + getToolMaterialReachBonus(item), EntityAttributeModifier.Operation.ADD_VALUE);
        var entityInteractionRangeModifier = new EntityAttributeModifier(ENTITY_INTERACTION_RANGE_MODIFIER_ID, entityExtraReach + getToolMaterialReachBonus(item), EntityAttributeModifier.Operation.ADD_VALUE);
        BLOCK_INTERACTION_RANGE.put(item, blockExtraReach);
        ENTITY_INTERACTION_RANGE.put(item, entityExtraReach);

        var componentBuilder = AttributeModifiersComponent.builder();
        List<AttributeModifiersComponent.Entry> modifiers =
                Lists.newArrayList(item.getComponents().getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT).modifiers());

        componentBuilder.add(EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE,
                blockInteractionRangeModifier,
                AttributeModifierSlot.HAND);
        componentBuilder.add(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE,
                entityInteractionRangeModifier,
                AttributeModifierSlot.HAND);

        for (AttributeModifiersComponent.Entry entry : modifiers) {
            componentBuilder.add(entry.attribute(), entry.modifier(), entry.slot());
        }

        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(item, builder ->
                builder.add(DataComponentTypes.ATTRIBUTE_MODIFIERS, componentBuilder.build())));
    }

    private static float getToolMaterialReachBonus(Item item) {
        if (!(item instanceof ToolItem toolItem)) return 0;
        ToolMaterial material = toolItem.getMaterial();
        return switch (material) {
            case ToolMaterials.WOOD -> 0;
            case ExtraToolMaterials.FLINT -> 0;
            case ExtraToolMaterials.OBSIDIAN -> 0;
            case ExtraToolMaterials.OXIDIZED_COPPER -> 0.2f;
            case ExtraToolMaterials.COPPER -> 0.2f;
            case ExtraToolMaterials.SILVER -> 0.2f;
            case ToolMaterials.GOLD -> 0.2f;
            case ExtraToolMaterials.RUSTED_IRON -> 0.3f;
            case ToolMaterials.IRON -> 0.3f;
            case ExtraToolMaterials.STEEL -> 0.4f;
            case ExtraToolMaterials.MITHRIL -> 0.55f;
            case ToolMaterials.NETHERITE -> 0.75f;
            default -> 0.0f;
        };
    }

    public static void bootstrap() {}

    static  {
        Registries.ITEM.forEach(item -> {
            switch (item) {
                case KnifeItem toolItem -> register(item, 0.1f, 0);
                case ScytheItem toolItem -> register(item, 1.25f);
                case MattockItem toolItem -> register(item, 0.6f);
                case HammerItem toolItem -> register(item, 0.35f);
                case BattleaxeItem toolItem -> register(item, 0.65f);
                case HatchetItem toolItem -> register(item, 0.25f, 0.1f);
                case DaggerItem toolItem -> register(item, 0);
                case HoeItem toolItem -> register(item, 0.7f);
                case ShovelItem toolItem -> register(item, 1.0f);
                case AxeItem toolItem -> register(item, 0.5f);
                case PickaxeItem toolItem -> register(item, 0.3f);
                case SwordItem toolItem -> register(item, 0.75f);
                default -> {
                }
            }
        });
        register(MACE, 0.85f);
        register(TRIDENT, 0.2f, 2.0f);
        register(STICK, 0, 0.5f);
        register(BONE, 0.2f);
        register(BAMBOO, 0, 0.8f);
    }
}
