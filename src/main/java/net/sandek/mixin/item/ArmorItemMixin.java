package net.sandek.mixin.item;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import net.sandek.item.armor.ExtraArmorMaterials;
import net.sandek.main.init.SandekArmorManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;

import java.util.List;

@Mixin(ArmorItem.class)
public abstract class ArmorItemMixin extends Item implements Equipment {
    @Shadow public abstract RegistryEntry<ArmorMaterial> getMaterial();

    public ArmorItemMixin(Settings settings) {
        super(settings);
    }

    @ModifyReturnValue(method = "getProtection", at = @At("TAIL"))
    private int sandek$getProtection(int original) {
        return MathHelper.floor(SandekArmorManager.ARMOR_PROPERTIES.get(this).armor());
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);
        if (getMaterial() == ExtraArmorMaterials.SILVER) {
            tooltip.add(Text.translatable("item.silver_armor.special_effect").formatted(Formatting.GRAY));
        }
    }

    @Mixin(ArmorItem.Type.class)
    public static abstract class TypeMixin {
        @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 11))
        private static int sandek$getHelmetBaseDamage(int constant) {
            return 5;
        }

        @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 16, ordinal = 0))
        private static int sandek$getChestplateBaseDamage(int constant) {
            return 8;
        }

        @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 15))
        private static int sandek$getLeggingsBaseDamage(int constant) {
            return 7;
        }

        @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 13))
        private static int sandek$getBootsBaseDamage(int constant) {
            return 4;
        }
    }
}
