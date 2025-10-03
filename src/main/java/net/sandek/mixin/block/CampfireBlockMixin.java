package net.sandek.mixin.block;

import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.CampfireBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.sandek.block.CampfireBurningState;
import net.sandek.block.entity.CampfireTickable;
import net.sandek.block.entity.CampfireTickingHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.block.CampfireBlock.*;

@Mixin(CampfireBlock.class)
public abstract class CampfireBlockMixin extends BlockWithEntity {
    private CampfireBlockMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sandek$setDefaultState(CallbackInfo ci) {
        this.setDefaultState(this.stateManager.getDefaultState()
                .with(LIT, false)
                .with(SIGNAL_FIRE, false)
                .with(WATERLOGGED, false)
                .with(FACING, Direction.NORTH)
                .with(CampfireTickingHandler.BURNING_STATE, CampfireBurningState.CINDER)
        );
    }

    @Inject(method = "onUseWithItem", at = @At("HEAD"), cancellable = true)
    private void sandek$tryAddFuel(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ItemActionResult> cir) {
        if (world.getBlockEntity(pos) instanceof CampfireBlockEntity campfireBlockEntity) {
            ItemStack itemStack = player.getStackInHand(hand);
            var campfireTickable = ((CampfireTickable) campfireBlockEntity);
            int i = CampfireTickingHandler.getItemBurningTime(itemStack.getItem());

            if (i > 0) {
                if (i + campfireTickable.getBurningTimeFromItem() > CampfireTickingHandler.MAX_HEADROOM) {
                    if (world.isClient) {
                        MutableText text = Text.translatable("campfire.fuel_too_much").styled(style -> style.withColor(0xDF5E08));
                        player.sendMessage(text, true);
                    }
                    cir.setReturnValue(ItemActionResult.success(world.isClient));
                    return;
                }
                ItemUsage.exchangeStack(itemStack, player, ItemStack.EMPTY);
                campfireTickable.addBurningTimeFromItem(i);
                world.playSound(null, pos, SoundEvents.BLOCK_WOOD_PLACE, SoundCategory.PLAYERS, 1.0f, 0.8f);
                cir.setReturnValue(ItemActionResult.success(world.isClient));
            }
        }
    }

    @Inject(method = "getPlacementState", at = @At("TAIL"), cancellable = true)
    private void sandek$getPlacementState(ItemPlacementContext ctx, CallbackInfoReturnable<BlockState> cir) {
        cir.setReturnValue(cir.getReturnValue().with(CampfireBlock.LIT, false));
    }

    @Inject(method = "appendProperties", at = @At("TAIL"))
    private void sandek$appendCustom(StateManager.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(CampfireTickingHandler.BURNING_STATE);
    }
}
