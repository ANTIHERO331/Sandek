package net.sandek.mixin.server.network;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.BlockHardness;
import net.sandek.entity.ai.ZombieEventHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(ServerPlayerInteractionManager.class)
public abstract class ServerPlayerInteractionManagerMixin {
    @Shadow @Final protected ServerPlayerEntity player;

    @Shadow protected ServerWorld world;

    @Shadow private BlockPos miningPos;

    @Inject(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerInteractionManager;continueMining(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;I)F", ordinal = 1))
    private void sandek$onMining(CallbackInfo ci) {
        BlockState blockState = this.world.getBlockState(this.miningPos);
        if (BlockHardness.isPortable(blockState)) return;
        this.player.addExhaustion(0.003f);
    }

    @Inject(method = "tryBreakBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;onBreak(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/entity/player/PlayerEntity;)Lnet/minecraft/block/BlockState;"))
    private void sandek$onBreak(BlockPos pos, CallbackInfoReturnable<Boolean> cir, @Local(name = "blockState") BlockState blockState) {
        if (!blockState.isAir() && blockState.getSoundGroup().getBreakSound() != SoundEvents.INTENTIONALLY_EMPTY) {
            CompletableFuture.runAsync(() -> ZombieEventHandler.onPlayerBlockBroken(world, pos, 32), player.server);
        }
    }

    @Inject(method = "interactItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/TypedActionResult;getValue()Ljava/lang/Object;"))
    private void sandek$checkReturnValue(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, CallbackInfoReturnable<ActionResult> cir,
                                         @Local(type = TypedActionResult.class) TypedActionResult<ItemStack> actionResult) {
        if (actionResult.getResult().isAccepted() && !stack.contains(DataComponentTypes.FOOD)) {
            CompletableFuture.runAsync(() -> ZombieEventHandler.onItemUsed(this.world, player, 16), player.server);
        }
    }
}
