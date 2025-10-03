package net.sandek.mixin.item;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.api.TickedUsage;
import net.sandek.block.RemappedHardnesses;
import net.sandek.world.SandekGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Redirect(method = "postMine", at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/ToolComponent;damagePerBlock()I", ordinal = 1))
    private int sandek$damageOther(ToolComponent instance, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) BlockPos pos) {
        if (RemappedHardnesses.isPortable(state)) return 0;

        if (instance.damagePerBlock() == 1) return (int) (RemappedHardnesses.get(state, world, pos) * 100);
        else return instance.damagePerBlock();
    }

    @Inject(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;canConsume(Z)Z"), cancellable = true)
    private void sandek$checkUsage(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir, @Local FoodComponent foodComponent) {
        if (foodComponent != null && ((TickedUsage) user).sandek$getLastUsedTicks() <= world.getGameRules().getInt(SandekGameRules.CONSUMING_COOLDOWN))
            cir.setReturnValue(TypedActionResult.pass(user.getStackInHand(hand)));
    }

    @Redirect(method = "finishUsing", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;eatFood(Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;Lnet/minecraft/component/type/FoodComponent;)Lnet/minecraft/item/ItemStack;"))
    private ItemStack sandek$resetUsingTicks(LivingEntity instance, World world, ItemStack stack, FoodComponent foodComponent) {
        if (instance instanceof PlayerEntity player) ((TickedUsage) player).sandek$resetLastUsedTicks();
        return instance.eatFood(world, stack, foodComponent);
    }
}
