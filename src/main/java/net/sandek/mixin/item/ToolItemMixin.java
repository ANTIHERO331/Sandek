package net.sandek.mixin.item;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.sandek.item.tool.ExtraToolMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(ToolItem.class)
public abstract class ToolItemMixin extends Item {
    @Shadow public abstract ToolMaterial getMaterial();

    public ToolItemMixin(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);
        if (getMaterial() == ExtraToolMaterials.SILVER) {
            tooltip.add(Text.translatable(Util.createTranslationKey("enchantment", Enchantments.SMITE.getValue())).formatted(Formatting.GRAY));
        }
    }
}
