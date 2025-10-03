package net.sandek.item.tool;

import com.google.common.base.Suppliers;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import net.sandek.item.SandekItems;
import net.sandek.main.Sandek;
import net.sandek.main.registry.SandekRegistries;
import net.sandek.tags.SandekBlockTags;

import java.util.function.Supplier;

public enum ExtraToolMaterials implements ToolMaterial {
    FLINT(SandekBlockTags.EMPTY, 400, 2, 0, 3, Ingredient::empty),
    OBSIDIAN(SandekBlockTags.EMPTY, 400, 2, 0, 0, Ingredient::empty),
    OXIDIZED_COPPER(SandekBlockTags.EMPTY, 960, 3, 0.5f, 5, Ingredient::empty),
    COPPER(SandekBlockTags.EMPTY, 1600, 4, 1, 10, () -> Ingredient.ofItems(SandekItems.COPPER_NUGGET)),
    SILVER(SandekBlockTags.EMPTY, 1600, 4, 1, 20, () -> Ingredient.ofItems(SandekItems.SILVER_NUGGET)),
    RUSTED_IRON(SandekBlockTags.EMPTY, 1120, 5, 1, 7, Ingredient::empty),
    STEEL(SandekBlockTags.EMPTY, 12800, 7, 3, 8, () -> Ingredient.ofItems(SandekItems.STEEL_NUGGET)),
    MITHRIL(SandekBlockTags.EMPTY, 25600, 8, 4, 24, () -> Ingredient.ofItems(SandekItems.MITHRIL_NUGGET));

    private final TagKey<Block> inverseTag;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    ExtraToolMaterials(
            final TagKey<Block> inverseTag,
            final int itemDurability,
            final float miningSpeed,
            final float attackDamage,
            final int enchantability,
            final Supplier<Ingredient> repairIngredient
    ) {
        this.inverseTag = inverseTag;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = Suppliers.memoize(repairIngredient::get);
    }

    @Override
    public int getDurability() {
        return this.itemDurability;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamage() {
        return this.attackDamage;
    }

    @Override
    public TagKey<Block> getInverseTag() {
        return this.inverseTag;
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    public static final class VanillaDurabilityModify {
        private static boolean freeze;

        public static int apply(ToolMaterial material) {
            return SandekRegistries.MATERIAL_DURABILITIY.get(material);
        }

        public static void init() {
            if (freeze) throw new RuntimeException("Map " + SandekRegistries.MATERIAL_DURABILITIY + " has already frozen!");

            freeze = true;
        }

        private static void register(int durability, ToolMaterial material) {
            SandekRegistries.MATERIAL_DURABILITIY.put(material, durability);
        }

        private static void register(int durability, ToolMaterial material, ToolMaterial... materials) {
            register(durability, material);
            for (ToolMaterial entry : materials) {
                register(durability, entry);
            }
        }

        static {
            register(400, ToolMaterials.WOOD);
            register(800, ToolMaterials.STONE);
            register(1600, ToolMaterials.GOLD);
            register(3200, ToolMaterials.IRON);
            register(6400, ToolMaterials.DIAMOND);
            register(51200, ToolMaterials.NETHERITE);
        }
    }

    public static class HarvestLevels {
        private static boolean initialized = false;

        public static int get(ToolMaterial material) {
            return SandekRegistries.MATERIAL_LEVEL.getOrDefault(material, 0);
        }

        public static void init() {
            if (initialized) Sandek.LOGGER.warn("Initialized Material level twice");
            initialized = true;
        }

        public static void register(int harvestLevel, ToolMaterial material) {
            SandekRegistries.MATERIAL_LEVEL.put(material, harvestLevel);
        }

        public static void register(int harvestLevel, ToolMaterial material, ToolMaterial... materials) {
            register(harvestLevel, material);
            for (ToolMaterial entry : materials) register(harvestLevel, entry);
        }

        static {
            register(1, ToolMaterials.WOOD, ToolMaterials.STONE, FLINT, OBSIDIAN, OXIDIZED_COPPER);
            register(2, ToolMaterials.GOLD, COPPER, SILVER, RUSTED_IRON);
            register(3, ToolMaterials.IRON);
            register(4, STEEL);
            register(5, ToolMaterials.DIAMOND, MITHRIL);
            register(6, ToolMaterials.NETHERITE);
        }
    }

    public static class Durability {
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
}
