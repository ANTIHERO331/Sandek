package net.sandek.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.sandek.api.CurrentBreakingPosGetter;
import net.sandek.client.assistance.ContinuousMining;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow
    @Final
    public GameOptions options;
    @Shadow
    @Nullable
    public ClientWorld world;
    @Shadow
    @Nullable
    public Screen currentScreen;
    @Shadow
    @Final
    public Mouse mouse;
    @Shadow
    @Nullable
    public HitResult crosshairTarget;

    @Unique
    private BlockState continuousMiningMatchingBlock = null;
    @Unique
    private boolean continuousMining = false;

    @Shadow
    protected abstract boolean doAttack();

    @Shadow
    @Nullable
    public ClientPlayerEntity player;

    @Inject(method = "joinWorld", at = @At("TAIL"))
    private void sandek$initContinuousMining(ClientWorld world, DownloadingTerrainScreen.WorldEntryReason worldEntryReason, CallbackInfo ci) {
        ContinuousMining.init();
    }

    @Inject(method = "openGameMenu", at = @At(value = "TAIL"))
    private void sandek$resetContinuousMining(boolean pauseOnly, CallbackInfo ci) {
        sandek$disableContinuousMining();
    }

    @Redirect(method = "doAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;resetLastAttackedTicks()V"))
    private void sandek$invalidate(ClientPlayerEntity instance) {
    }

    @Inject(method = "handleInputEvents", at = @At(value = "HEAD"))
    private void sandek$checkContinuousMining(CallbackInfo ci) {
        if (player != null && player.isCreative()) {
            sandek$disableContinuousMining();
            return;
        }

        if (continuousMining && (options.attackKey.isPressed())) {
            sandek$disableContinuousMining();
        }
    }

    @Redirect(method = "handleBlockBreaking", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleManager;addBlockBreakingParticles(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)V"))
    private void sandek$invalidate(ParticleManager instance, BlockPos pos, Direction direction) {
    }

    @Inject(method = "handleBlockBreaking", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/ParticleManager;addBlockBreakingParticles(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)V"))
    private void sandek$listenKeys(boolean breaking, CallbackInfo ci, @Local BlockPos blockPos) {
        if (player != null && player.isCreative()) {
            sandek$disableContinuousMining();
            return;
        }
        if (options.useKey.isPressed() && !continuousMining) {
            continuousMiningMatchingBlock = world.getBlockState(blockPos);
            continuousMining = true;
        }
    }

    @ModifyVariable(method = "handleBlockBreaking", at = @At("HEAD"), argsOnly = true)
    private boolean sandek$modifyBreaking(boolean value) {
        if (player != null && player.isCreative()) {
            sandek$disableContinuousMining();
            return value;
        }

        if (continuousMining && this.crosshairTarget != null && this.crosshairTarget.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockHitResult = (BlockHitResult) this.crosshairTarget;
            BlockPos blockPos = blockHitResult.getBlockPos();

            return this.currentScreen == null && this.mouse.isCursorLocked()
                    && ContinuousMining.isTargetBlockMatching(world, continuousMiningMatchingBlock, world.getBlockState(blockPos));
        }

        return value;
    }

    @Unique
    private void sandek$disableContinuousMining() {
        continuousMiningMatchingBlock = null;
        continuousMining = false;
    }
}
