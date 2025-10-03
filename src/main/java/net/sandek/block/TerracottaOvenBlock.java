package net.sandek.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.entity.SandekBlockEntityTypes;
import net.sandek.block.entity.TerracottaOvenBlockEntity;
import org.jetbrains.annotations.Nullable;

public class TerracottaOvenBlock extends OvenBlock {
    private static final MapCodec<TerracottaOvenBlock> CODEC = createCodec(TerracottaOvenBlock::new);

    private TerracottaOvenBlock(Settings settings) {
        this(0, settings);
    }

    public TerracottaOvenBlock(int furnaceLevel, Settings settings) {
        super(furnaceLevel, settings);
    }

    @Override
    protected void openScreen(World world, BlockPos pos, PlayerEntity player) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof TerracottaOvenBlockEntity terracottaOvenBlock) {
            player.openHandledScreen(terracottaOvenBlock);
            player.incrementStat(Stats.INTERACT_WITH_FURNACE);
        }
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new TerracottaOvenBlockEntity(getFurnaceLevel(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateLeveledTicker(world, type, SandekBlockEntityTypes.TERRACOTTA_OVEN);
    }

    @Override
    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (newState.getBlock() instanceof TerracottaOvenBlock) return;
        super.onStateReplaced(state, world, pos, newState, moved);
    }

    @Override
    protected MapCodec<TerracottaOvenBlock> getCodec() {
        return CODEC;
    }
}
