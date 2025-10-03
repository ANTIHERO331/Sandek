package net.sandek.mixin.client.network;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.sandek.api.CurrentBreakingPosGetter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin implements CurrentBreakingPosGetter {
    @Shadow @Final private MinecraftClient client;

    @Shadow private ItemStack selectedStack;

    @Shadow private BlockPos currentBreakingPos;

    @Redirect(method = "cancelBlockBreaking", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;resetLastAttackedTicks()V"))
    private void sandek$cancelLastAttackedTickResetting(ClientPlayerEntity instance) {}

    @ModifyExpressionValue(method = "isCurrentlyBreaking", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;areItemsAndComponentsEqual(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z"))
    private boolean sandek$canCurrentlyBreaking(boolean original, @Local(argsOnly = true) BlockPos pos, @Local ItemStack stack) {
        BlockState state = client.world.getBlockState(pos);
        return ItemStack.areItemsEqual(stack, this.selectedStack) || stack.getMiningSpeedMultiplier(state) == this.selectedStack.getMiningSpeedMultiplier(state);
    }

    @Inject(
            method = "updateBlockBreakingProgress",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/tutorial/TutorialManager;onBlockBreaking(Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;F)V", shift = At.Shift.AFTER, ordinal = 1)
    )
    private void sandek$onProgressUpdated(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        float delta = this.client.world.getBlockState(pos).calcBlockBreakingDelta(this.client.player, this.client.player.getWorld(), pos) * 16;
        Random random = Random.create();
        if (delta > 0 && random.nextDouble() < delta * 4) client.particleManager.addBlockBreakingParticles(pos, direction);
    }

    @Override
    public BlockPos getCurrentBreakingPos() {
        return currentBreakingPos;
    }
}
