package net.sandek.client.model;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.UseAction;

import static net.minecraft.client.item.ModelPredicateProviderRegistry.*;
import static net.minecraft.item.Items.*;
import static net.sandek.item.SandekItems.*;

public class SandekModelPredicates {
    public static final Identifier BLOCKING_OVERRIDE_ID = Identifier.ofVanilla("blocking");

    public static void init() {}

    static {
        register(OXIDIZED_COPPER_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(OXIDIZED_COPPER_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(OXIDIZED_COPPER_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(OXIDIZED_COPPER_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(OXIDIZED_COPPER_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(COPPER_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(COPPER_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(COPPER_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(COPPER_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(COPPER_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(SILVER_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(SILVER_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(SILVER_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(SILVER_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(SILVER_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(GOLDEN_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(GOLDEN_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(GOLDEN_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(GOLDEN_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(GOLDEN_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(RUSTED_IRON_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(RUSTED_IRON_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(RUSTED_IRON_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(RUSTED_IRON_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(RUSTED_IRON_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(IRON_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(IRON_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(IRON_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(IRON_BATTLEAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(IRON_HAMMER, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(NETHERITE_SWORD, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(NETHERITE_PICKAXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
        register(NETHERITE_AXE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
//        register(NETHERITE_BATTLEAXE, BLOCKING_OVERRIDE, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
//        register(NETHERITE_HAMMER, BLOCKING_OVERRIDE, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);

        register(MACE, BLOCKING_OVERRIDE_ID, (stack, world, entity, seed) -> entity instanceof PlayerEntity && stack.getUseAction() == UseAction.BLOCK && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0f : 0.0f);
    }
}
