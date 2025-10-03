package net.sandek.mixin.server.network;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.sandek.block.RemappedHardnesses;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerInteractionManager.class)
public abstract class ServerPlayerInteractionManagerMixin {
    @Shadow @Final protected ServerPlayerEntity player;

    @Shadow protected ServerWorld world;

    @Shadow private BlockPos miningPos;

    @Definition(id = "blockState", local = @Local(type = BlockState.class))
    @Definition(id = "world", field = "Lnet/minecraft/server/network/ServerPlayerInteractionManager;world:Lnet/minecraft/server/world/ServerWorld;")
    @Definition(id = "getBlockState", method = "Lnet/minecraft/server/world/ServerWorld;getBlockState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/BlockState;")
    @Definition(id = "miningPos", field = "Lnet/minecraft/server/network/ServerPlayerInteractionManager;miningPos:Lnet/minecraft/util/math/BlockPos;")
    @Expression("blockState = this.world.getBlockState(this.miningPos)")
    @Inject(method = "update", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    private void sandek$onMining(CallbackInfo ci) {
        BlockState blockState = this.world.getBlockState(this.miningPos);
        if (RemappedHardnesses.isPortable(blockState)) return;
        this.player.addExhaustion(0.003f);
    }
}
