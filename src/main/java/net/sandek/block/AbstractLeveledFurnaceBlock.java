package net.sandek.block;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.sandek.block.entity.AbstractLeveledFurnaceBlockEntity;
import net.sandek.network.payload.s2c.FurnaceLevelPayload;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class AbstractLeveledFurnaceBlock extends AbstractFurnaceBlock {
    private final int furnaceLevel;

    protected AbstractLeveledFurnaceBlock(int furnaceLevel, Settings settings) {
        super(settings);
        this.furnaceLevel = furnaceLevel;
    }

    public int getFurnaceLevel() {
        return furnaceLevel;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) {
            return ActionResult.SUCCESS;
        } else {
            Direction facing = state.get(FACING);
            BlockState offsetedState = world.getBlockState(pos.offset(facing));
            if (!isFaceFullSquare(offsetedState.getCollisionShape(world, pos), facing.getOpposite())) {
                this.openScreen(world, pos, player);
                ServerPlayNetworking.send((ServerPlayerEntity) player, new FurnaceLevelPayload(furnaceLevel));
            }
            return ActionResult.CONSUME;
        }
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        Direction facing = state.get(FACING);
        BlockState offsetedState = world.getBlockState(pos.offset(facing));
        if (isFaceFullSquare(offsetedState.getCollisionShape(world, pos), facing.getOpposite())) state.with(LIT, false);

        super.scheduledTick(state, world, pos, random);
    }

    @Override
    public abstract void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random);

    @Nullable
    protected static <T extends BlockEntity> BlockEntityTicker<T> validateLeveledTicker(
            World world, BlockEntityType<T> givenType, BlockEntityType<? extends AbstractLeveledFurnaceBlockEntity> expectedType
    ) {
        return world.isClient ? null : validateTicker(givenType, expectedType, AbstractLeveledFurnaceBlockEntity::tick);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.sandek.furnace_level_hint" + furnaceLevel).formatted(Formatting.DARK_GREEN));
        super.appendTooltip(stack, context, tooltip, options);
    }
}
