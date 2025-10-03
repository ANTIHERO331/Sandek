package net.sandek.mixin.block;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FallingBlock.class)
public abstract class FallingBlockMixin extends Block implements LandingBlock {
    @Shadow
    public static boolean canFallThrough(BlockState state) {
        return false;
    }

    @Shadow protected abstract void configureFallingBlockEntity(FallingBlockEntity entity);

    private FallingBlockMixin(Settings settings) {
        super(settings);
    }

    @ModifyReturnValue(method = "canFallThrough", at = @At(value = "TAIL"))
    private static boolean sandek$canFallThroughTorch(boolean original, @Local(argsOnly = true) BlockState state) {
        return original || state.getBlock() instanceof TorchBlock;
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (world.isClient) return;

        if (canFallThrough(world.getBlockState(pos.down())) && pos.getY() >= world.getBottomY()) {
            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.spawnFromBlock(world, pos, state);
            this.configureFallingBlockEntity(fallingBlockEntity);
        }
    }
}
