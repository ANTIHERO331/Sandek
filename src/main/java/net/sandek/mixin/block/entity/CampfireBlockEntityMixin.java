package net.sandek.mixin.block.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.CampfireBlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Clearable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.CampfireBurningState;
import net.sandek.block.entity.CampfireTickable;
import net.sandek.block.entity.CampfireTickingHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CampfireBlockEntity.class)
public abstract class CampfireBlockEntityMixin extends BlockEntity implements Clearable, CampfireTickable {
    @Unique
    private int burningTime = 0;
    @Unique
    private int burningTimeFromItem = 0;
    @Unique
    private int ticksSinceLit = 0;

    public CampfireBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Inject(method = "litServerTick", at = @At("HEAD"))
    private static void sandek$litTickOther(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire, CallbackInfo ci) {
        var tickable = ((CampfireTickable) campfire);
        tickable.increaseTickSinceLit();

        if (tickable.getBurningTimeFromItem() > 0) {
            tickable.decreaseBurningTimeFromItem(16);
            tickable.addBurningTime(16);
        } else {
            tickable.decreaseBurningTime();
        }
        campfire.markDirty();

        int i = tickable.getBurningTime();
        if (tickable.getTicksSinceLit() % 10 == 0) {
            if (i <= 0) {
                world.setBlockState(pos, state
                        .with(CampfireBlock.LIT, false)
                        .with(CampfireTickingHandler.BURNING_STATE, CampfireBurningState.CINDER)
                );
            } else if (i > 4800) {
                world.setBlockState(pos, state
                        .with(CampfireBlock.SIGNAL_FIRE, true)
                        .with(CampfireBlock.LIT, true)
                        .with(CampfireTickingHandler.BURNING_STATE, CampfireBurningState.SIGNAL_FIRE)
                );
            } else {
                world.setBlockState(pos, state
                        .with(CampfireBlock.LIT, true)
                        .with(CampfireTickingHandler.BURNING_STATE, CampfireTickingHandler.transformTicks(i))
                );
            }
        }
    }

    @Inject(method = "unlitServerTick", at = @At("HEAD"))
    private static void sandek$unlitTickOther(World world, BlockPos pos, BlockState state, CampfireBlockEntity campfire, CallbackInfo ci) {
        ((CampfireTickable) campfire).resetTicksSinceLit();
    }

    @ModifyConstant(method = "clientTick", constant = @Constant(floatValue = 0.11F))
    private static float sandek$getSmokeRate(float constant, @Local(argsOnly = true) BlockState state) {
        return state.get(CampfireBlock.SIGNAL_FIRE) ? constant : 0.07f;
    }

    @Inject(method = "readNbt", at = @At("TAIL"))
    private void sandek$readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup, CallbackInfo ci) {
        burningTime = nbt.getInt(CampfireTickingHandler.BURNING_TIME_KEY);
        burningTimeFromItem = nbt.getInt(CampfireTickingHandler.BURNING_TIME_FROM_ITEM_KEY);
        ticksSinceLit = nbt.getInt(CampfireTickingHandler.TICKS_SINCE_LIT_KEY);
    }

    @Inject(method = "writeNbt", at = @At("TAIL"))
    private void sandek$writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup, CallbackInfo ci) {
        nbt.putInt(CampfireTickingHandler.BURNING_TIME_KEY, burningTime);
        nbt.putInt(CampfireTickingHandler.BURNING_TIME_FROM_ITEM_KEY, burningTimeFromItem);
        nbt.putInt(CampfireTickingHandler.TICKS_SINCE_LIT_KEY, ticksSinceLit);
    }

    @Override
    public int getBurningTime() {
        return burningTime;
    }

    @Override
    public int getBurningTimeFromItem() {
        return burningTimeFromItem;
    }

    @Override
    public void addBurningTime(int burningTime) {
        this.burningTime += burningTime;
        if (this.burningTime < 0) this.burningTime = 0;
    }

    @Override
    public void addBurningTimeFromItem(int value) {
        this.burningTimeFromItem += value;
        if (this.burningTimeFromItem < 0) this.burningTimeFromItem = 0;
    }

    @Override
    public void increaseBurningTime() {
        this.burningTime++;
    }

    @Override
    public void decreaseBurningTime() {
        if (burningTime > 0) burningTime--;
        else burningTime = 0;
    }

    @Override
    public void decreaseBurningTimeFromItem(int value) {
        burningTimeFromItem -= value;
    }

    @Override
    public void increaseTickSinceLit() {
        ticksSinceLit++;
    }

    @Override
    public void resetTicksSinceLit() {
        ticksSinceLit = 0;
    }

    @Override
    public int getTicksSinceLit() {
        return ticksSinceLit;
    }
}
