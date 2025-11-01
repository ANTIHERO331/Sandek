package net.sandek.mixin.client.network;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.sandek.api.CurrentBreakingPosGetter;
import net.sandek.block.BlockHardness;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin implements CurrentBreakingPosGetter {
    @Shadow @Final private MinecraftClient client;

    @Shadow private ItemStack selectedStack;

    @Shadow private BlockPos currentBreakingPos;

    @Shadow protected abstract ActionResult interactBlockInternal(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult);

    @Shadow public abstract void pickFromInventory(int slot);

    @Unique
    private Item sandek$lastPlacedBlockItem = Items.AIR;
    @Unique
    private int sandek$lastPlacedBlockResetTimer = 0;

    @Inject(method = "tick", at = @At("TAIL"))
    private void sandek$tickCustom(CallbackInfo ci) {
        if (!client.player.getActiveItem().isOf(sandek$lastPlacedBlockItem)) {
            sandek$lastPlacedBlockResetTimer++;
            if (sandek$lastPlacedBlockResetTimer > 100) {
                sandek$lastPlacedBlockResetTimer = 0;
                sandek$lastPlacedBlockItem = Items.AIR;
            }
        } else {
            sandek$lastPlacedBlockResetTimer = 0;
        }
    }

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
        BlockState state = this.client.world.getBlockState(pos);
        if (BlockHardness.isPortable(state)) return;
        float delta = state.calcBlockBreakingDelta(this.client.player, this.client.world, pos) * 16;
        Random random = Random.create();
        if (delta > 0 && random.nextDouble() < delta * 4) client.particleManager.addBlockBreakingParticles(pos, direction);
    }

    @Redirect(method = "method_41933", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;interactBlockInternal(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;"))
    private ActionResult sandek$hook(ClientPlayerInteractionManager instance, ClientPlayerEntity player, Hand hand, BlockHitResult hitResult) {
        ItemStack stack = player.getStackInHand(hand);
        ActionResult actionResult = interactBlockInternal(player, hand, hitResult);
        if (stack.getItem() instanceof BlockItem) {
            sandek$lastPlacedBlockItem = stack.getItem();
        }
        return actionResult;
    }

    @Inject(method = "method_41933", at = @At("TAIL"))
    private void sandek$tryReplenishBlockItem(MutableObject<ActionResult> mutableObject, ClientPlayerEntity clientPlayerEntity, Hand hand, BlockHitResult blockHitResult, int sequence, CallbackInfoReturnable<Packet<ServerPlayPacketListener>> cir) {
        if (sandek$lastPlacedBlockItem != Items.AIR && clientPlayerEntity.getStackInHand(hand).isEmpty()) {
            PlayerInventory inventory = clientPlayerEntity.getInventory();
            DefaultedList<ItemStack> main = inventory.main;

            for (int m = 0; m < main.size(); m++) {
                if (m < 9 && main.get(m).isOf(sandek$lastPlacedBlockItem)) {
                    inventory.selectedSlot = m;
                    return;
                }

                if (m >= 9 && main.get(m).isOf(sandek$lastPlacedBlockItem)) {
                    pickFromInventory(m);
                    return;
                }
            }
        }
    }

    @Override
    public BlockPos getCurrentBreakingPos() {
        return currentBreakingPos;
    }
}
