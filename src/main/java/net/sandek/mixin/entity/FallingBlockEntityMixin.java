package net.sandek.mixin.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.main.registry.SandekRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FallingBlockEntity.class)
public abstract class FallingBlockEntityMixin extends Entity {
    public FallingBlockEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;I)Z"))
    private boolean sandek$dropReplaceables(World instance, BlockPos pos, BlockState state, int flags) {
        if (SandekRegistries.DROPPABLE_REPLACEABLE_BLOCK.hasValue(state.getBlock()) && !instance.isClient)
            Block.dropStacks(state, getWorld(), pos, getWorld().getBlockEntity(pos), null, ItemStack.EMPTY);
        return instance.setBlockState(pos, state, flags);
    }
}
