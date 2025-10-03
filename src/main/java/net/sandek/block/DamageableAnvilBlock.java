package net.sandek.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.LandingBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.sandek.entity.FallingAnvilEntity;
import org.jetbrains.annotations.Nullable;

public class DamageableAnvilBlock extends BlockWithEntity implements LandingBlock {
    public final ToolMaterial material;
    public final int maxDamage;
//    public final int level;

    public DamageableAnvilBlock(ToolMaterial material, Settings settings) {
        super(settings);
        this.material = material;
        maxDamage = material.getDurability() * 31;

    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (canAnvilFallThrough(world.getBlockState(pos.down()), world, pos) && pos.getY() >= world.getBottomY()) {
            FallingAnvilEntity fallingBlockEntity = FallingAnvilEntity.spawnFromBlock(world, pos, state);
            fallingBlockEntity.setHurtEntities(2.0F, 40);
        }
    }

    public static boolean canAnvilFallThrough(BlockState state, BlockView world, BlockPos pos) {
        return state.isAir() || state.isIn(BlockTags.FIRE) || state.isLiquid() || state.getCollisionShape(world, pos).isEmpty() || state.isReplaceable();
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return null;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return null;
    }

    @Override
    public void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) {
        LandingBlock.super.onLanding(world, pos, fallingBlockState, currentStateInPos, fallingBlockEntity);
    }
}
