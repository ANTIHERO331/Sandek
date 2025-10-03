package net.sandek.mixin.item;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.ShearsItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.api.TickedUsage;
import net.sandek.block.RemappedHardnesses;
import net.sandek.world.SandekGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShearsItem.class)
public abstract class ShearsItemMixin extends Item {
    public ShearsItemMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "useOnBlock", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$checkUsingTicks(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (context.getPlayer() == null) return;
        if (((TickedUsage) context.getPlayer()).sandek$getLastUsedTicks() <= context.getWorld().getGameRules().getInt(SandekGameRules.ITEM_USE_COOLDOWN)) cir.setReturnValue(ActionResult.PASS);
    }

    @Inject(method = "useOnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;damage(ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)V"))
    private void sandek$resetUsingTicks(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir, @Local PlayerEntity playerEntity) {
        ((TickedUsage) playerEntity).sandek$resetLastUsedTicks();
    }

    @ModifyConstant(method = "postMine", constant = @Constant(intValue = 1))
    private int sandek$getDamageAmount(int constant, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) BlockPos pos) {
        return (int) (RemappedHardnesses.get(state, world, pos) * 100);
    }

    @ModifyConstant(method = "useOnBlock", constant = @Constant(intValue = 1))
    private int sandek$getDamageAmount1(int constant, @Local World world, @Local(ordinal = 0) BlockState state, @Local BlockPos pos) {
        return (int) (RemappedHardnesses.get(state, world, pos) * 100);
    }
}
