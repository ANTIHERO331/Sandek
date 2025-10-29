package net.sandek.mixin.item;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentMapImpl;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.sandek.component.NutritionComponent;
import net.sandek.item.tool.ItemHarvestLevel;
import net.sandek.main.init.StackLimit;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements ComponentHolder {
    @Shadow public abstract Item getItem();

    @Shadow
    public abstract int getMaxDamage();

    @Shadow
    public abstract int getDamage();

    @Shadow
    @Final
    ComponentMapImpl components;

    @Shadow
    public abstract int getItemBarColor();

    @Definition(id = "stack", local = @Local(type = ItemStack.class, argsOnly = true))
    @Definition(id = "getCount", method = "Lnet/minecraft/item/ItemStack;getCount()I")
    @Definition(id = "getMaxCount", method = "Lnet/minecraft/item/ItemStack;getMaxCount()I")
    @Expression("stack.getCount() > stack.getMaxCount()")
    @ModifyExpressionValue(method = "validate", at = @At("MIXINEXTRAS:EXPRESSION"))
    private static boolean sandek$cancelCountCheck(boolean original) {
        return false;
    }

    @ModifyReturnValue(method = "getMaxCount", at = @At("TAIL"))
    private int sandek$modifyMaxCount(int original) {
        return StackLimit.query(getItem());
    }

    @Inject(method = "getTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;appendTooltip(Lnet/minecraft/component/ComponentType;Lnet/minecraft/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/item/tooltip/TooltipType;)V", ordinal = 0))
    private void sandek$appendHarvestLevel(Item.TooltipContext context, @Nullable PlayerEntity player, TooltipType type, CallbackInfoReturnable<List<Text>> cir, @Local(name = "list") List<Text> list) {
        ItemHarvestLevel.appendTooltip((ItemStack) (Object) this, list);
    }

    @Redirect(method = "getTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/tooltip/TooltipType;isAdvanced()Z"))
    private boolean sandek$invalidate(TooltipType instance) {
        return false;
    }

    @Inject(method = "getTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/Item;isEnabled(Lnet/minecraft/resource/featuretoggle/FeatureSet;)Z"))
    private void sandek$appendTail(Item.TooltipContext context, @Nullable PlayerEntity player, TooltipType type, CallbackInfoReturnable<List<Text>> cir, @Local(name = "list") List<Text> list) {
        if (this.getMaxDamage() != 0) {
            MutableText dura = Text.translatable("item.durability",
                    Text.literal(String.valueOf(this.getMaxDamage() - this.getDamage())).withColor(getItemBarColor()),
                    Text.literal(String.valueOf(this.getMaxDamage())).formatted(Formatting.DARK_GRAY)
            );
            list.add(dura);
        }

        NutritionComponent.appendTooltip((ItemStack) (Object) this, list);

        if (type.isAdvanced()) {
            list.add(Text.literal(Registries.ITEM.getId(this.getItem()).toString()).formatted(Formatting.DARK_GRAY));
            int i = this.components.size();
            if (i > 0) {
                list.add(Text.translatable("item.components", i).formatted(Formatting.DARK_GRAY));
            }
        }
    }
}
