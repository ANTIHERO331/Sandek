package net.sandek.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.sandek.block.entity.OvenBlockEntity;
import net.sandek.block.entity.SandekBlockEntityTypes;
import org.jetbrains.annotations.Nullable;

public class OvenBlock extends AbstractLeveledFurnaceBlock {
    private static final MapCodec<OvenBlock> CODEC = createCodec(OvenBlock::new);

    private OvenBlock(Settings settings) {
        this(0, settings);
    }

    public OvenBlock(int furnaceLevel, Settings settings) {
        super(furnaceLevel, settings);
    }

    @Override
    protected MapCodec<? extends AbstractFurnaceBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected void openScreen(World world, BlockPos pos, PlayerEntity player) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof OvenBlockEntity ovenBlockEntity) {
            player.openHandledScreen(ovenBlockEntity);
            player.incrementStat(Stats.INTERACT_WITH_FURNACE);
        }
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new OvenBlockEntity(getFurnaceLevel(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateLeveledTicker(world, type, SandekBlockEntityTypes.OVEN);
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        BlockState downState = world.getBlockState(pos.down());
        if (downState.isOf(Blocks.FIRE) && random.nextDouble() < 0.5) {
            world.setBlockState(pos, SandekBlocks.TERRACOTTA_OVEN.getStateWithProperties(state));
        }
        if (downState.isOf(Blocks.CAMPFIRE) && downState.get(CampfireBlock.LIT) == true) {
            world.setBlockState(pos, SandekBlocks.TERRACOTTA_OVEN.getStateWithProperties(state));
        }
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        BlockState downState = world.getBlockState(pos.down());
        if (downState.isOf(Blocks.FIRE) || (downState.isOf(Blocks.CAMPFIRE) && downState.get(CampfireBlock.LIT) == true)) {
            world.addImportantParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    true,
                    pos.getX() + 0.5 + random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1),
                    pos.getY() + random.nextDouble() + random.nextDouble(),
                    pos.getZ() + 0.5 + random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1),
                    0.0,
                    0.07,
                    0.0);
        }

        if (state.get(LIT)) {
            Direction direction = state.get(FACING);
            Direction.Axis axis = direction.getAxis();
            double x = pos.getX() + 0.5;
            double y = pos.getY();
            double z = pos.getZ() + 0.5;
            if (random.nextDouble() < 0.1) {
                world.playSound(x, y, z, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
            }

            double h = random.nextDouble() * 0.6 - 0.3;
            double xShift = axis == Direction.Axis.X ? direction.getOffsetX() * 0.52 : h;
            double yShift = random.nextDouble() * 6.0 / 16.0;
            double zShift = axis == Direction.Axis.Z ? direction.getOffsetZ() * 0.52 : h;
            world.addParticle(ParticleTypes.SMOKE, x + xShift, y + yShift, z + zShift, 0.0, 0.0, 0.0);
            world.addParticle(ParticleTypes.FLAME, x + xShift, y + yShift, z + zShift, 0.0, 0.0, 0.0);
        }
    }
}
