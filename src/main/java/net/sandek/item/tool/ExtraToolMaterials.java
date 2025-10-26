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
}
