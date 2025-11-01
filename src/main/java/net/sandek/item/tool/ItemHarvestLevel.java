package net.sandek.item.tool;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.sandek.component.SandekComponentTypes;
import net.sandek.main.Sandek;

import java.util.List;

import static net.minecraft.item.ToolMaterials.*;
import static net.sandek.item.tool.ExtraToolMaterials.*;

public class ItemHarvestLevel {
    private static boolean freeze = false;

    public static int query(ItemStack stack) {
        return stack.getOrDefault(SandekComponentTypes.HARVEST_LEVEL, 0);
    }

    public static void appendTooltip(ItemStack stack, List<Text> tooltip) {
        Integer harvestLevel = stack.get(SandekComponentTypes.HARVEST_LEVEL);
        if (harvestLevel != null && harvestLevel > 0) {
            tooltip.add(Text.translatable("item.sandek.tooltip.harvest_level." + harvestLevel).formatted(Formatting.DARK_GREEN));
        }
    }

    public static void bootstrap() {
        if (freeze) {
            Sandek.LOGGER.error("Initialized item harvest level twice");
            return;
        }
        freeze = true;
    }

    private static void register(ToolMaterial toolMaterial, int harvestLevel) {
        Registries.ITEM.stream().forEach(item -> {
            if (item instanceof ToolItem toolItem && toolItem.getMaterial() == toolMaterial) {
                register(item, harvestLevel);
            }
        });
    }

    private static void register(Item item, int harvestLevel) {
        DefaultItemComponentEvents.MODIFY.register(
                context -> context.modify(item, builder -> builder.add(SandekComponentTypes.HARVEST_LEVEL, harvestLevel))
        );
    }

    static {
        register(WOOD, 1);
        register(STONE, 1);
        register(FLINT, 1);
        register(OBSIDIAN, 1);
        register(OXIDIZED_COPPER, 1);
        register(GOLD, 2);
        register(COPPER, 2);
        register(SILVER, 2);
        register(RUSTED_IRON, 2);
        register(IRON, 3);
        register(STEEL, 4);
        register(DIAMOND, 5);
        register(MITHRIL, 5);
        register(NETHERITE, 6);
    }
}
