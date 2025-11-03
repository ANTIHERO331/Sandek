package net.sandek.mixin.block;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.sandek.block.BlockHardness;
import net.sandek.main.registry.SandekRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractBlock.class)
public abstract class AbstractBlockMixin implements ToggleableFeature {
    @Redirect(method = "calcBlockBreakingDelta", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;getHardness(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)F"))
    private float sandek$getHardness(BlockState instance, BlockView world, BlockPos blockPos) {
        return BlockHardness.get(instance, world, blockPos);
    }

    @ModifyVariable(method = "calcBlockBreakingDelta", at = @At("STORE"), name = "i")
    private int sandek$modifyDivisor(int value, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) PlayerEntity player) {
        return player.getHungerManager().getFoodLevel() > 0 || player.getHungerManager().getSaturationLevel() > 0 ? 30 : 100;
    }

    @ModifyReturnValue(method = "calcBlockBreakingDelta", at = @At("TAIL"))
    private float sandek$modifyDelta(float original, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) PlayerEntity player) {
        return player.canHarvest(state) ? original : 0;
    }

    @Mixin(AbstractBlock.AbstractBlockState.class)
    public static abstract class AbstractBlockStateMixin {
        @Shadow public abstract Block getBlock();

        @ModifyReturnValue(method = "isReplaceable", at = @At("RETURN"))
        private boolean sandek$isReplaceable(boolean original) {
            return original || SandekRegistries.DROPPABLE_REPLACEABLE_BLOCK.hasValue(getBlock());
        }
    }
}
