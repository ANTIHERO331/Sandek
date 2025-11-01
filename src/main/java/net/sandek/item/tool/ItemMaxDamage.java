package net.sandek.item.tool;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.sandek.main.Sandek;

public final class ItemMaxDamage {
    private static boolean freeze;

    public static void bootstrap() {
        if (freeze) {
            Sandek.LOGGER.error("Initialized item durability modification twice");
            return;
        }
        freeze = true;
    }

    private static void register(ToolMaterial toolMaterial, int baseMaxDamage) {
        Registries.ITEM.forEach(item -> {
            if (item instanceof ToolItem toolItem && toolItem.getMaterial() == toolMaterial)
                register(item, baseMaxDamage * getMultiplier(toolItem));
        });
    }

    private static void register(Item item, int maxDamage) {
        if (item.getMaxCount() != 1) throw new IllegalStateException("Item cannot have both durability and be stackable");

        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(item, builder -> builder.add(DataComponentTypes.MAX_DAMAGE, maxDamage)));
    }

    static {
        register(ToolMaterials.WOOD, 400);
        register(ToolMaterials.STONE, 800);
        register(ToolMaterials.GOLD, 1600);
        register(ToolMaterials.IRON, 3200);
        register(ToolMaterials.DIAMOND, 6400);
        register(ToolMaterials.NETHERITE, 51200);
        for (ExtraToolMaterials toolMaterial : ExtraToolMaterials.values()) {
            register(toolMaterial, toolMaterial.getDurability());
        }
        register(Items.SHIELD, 33600);
    }

    public static int getMultiplier(ToolItem toolItem) {
        return switch (toolItem) {
            case KnifeItem item -> 1;
            case ScytheItem item -> 2;
            case MattockItem item -> 4;
            case HammerItem item -> 5;
            case BattleaxeItem item -> 4;
            case HatchetItem item -> 1;
            case DaggerItem item -> 1;
            case HoeItem item -> 2;
            case ShovelItem item -> 1;
            case AxeItem item -> 3;
            case PickaxeItem item -> 3;
            case SwordItem item -> 2;
            default -> 1;
        };
    }
}
