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
import net.sandek.block.RemappedHardnesses;
import net.sandek.main.registry.SandekRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(AbstractBlock.class)
public abstract class AbstractBlockMixin implements ToggleableFeature {
    @ModifyVariable(method = "calcBlockBreakingDelta", at = @At("STORE"), name = "f")
    private float sandek$multiplyHardness(float value, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) BlockView world, @Local(argsOnly = true) BlockPos pos) {
        return RemappedHardnesses.get(state, world, pos) * 20;
    }

    @ModifyVariable(method = "calcBlockBreakingDelta", at = @At("STORE"), name = "i")
    private int sandek$modifyDivisor(int value, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) PlayerEntity player) {
        return player.getHungerManager().getFoodLevel() > 0 || player.getHungerManager().getSaturationLevel() > 0 ? 30 : 100;
    }

    @ModifyReturnValue(method = "calcBlockBreakingDelta", at = @At("TAIL"))
    private float sandek$modifyDelta(float original, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) PlayerEntity player) {
        if (!player.canHarvest(state)) return 0;
        return RemappedHardnesses.isPortable(state) ? original / 0.4f : original;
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
