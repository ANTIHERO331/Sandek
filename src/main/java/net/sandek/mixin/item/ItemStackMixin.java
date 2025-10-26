package net.sandek.mixin.item;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.component.ComponentHolder;
import net.minecraft.item.*;
import net.sandek.main.init.StackLimit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements ComponentHolder {
    @Shadow public abstract Item getItem();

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
}
