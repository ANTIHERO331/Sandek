package net.sandek.mixin.item;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.Block;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import net.sandek.api.TickedUsage;
import net.sandek.block.BlockHardness;
import net.sandek.entity.ai.ZombieEventHandler;
import net.sandek.world.SandekGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin extends Item {
    @Shadow public abstract Block getBlock();

    public BlockItemMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$checkUsedTicks(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (context.getPlayer() == null || context.getPlayer().isCreative()) return;
        boolean isHungry = context.getPlayer().getHungerManager().getFoodLevel() == 0 && context.getPlayer().getHungerManager().getSaturationLevel() == 0
                && Block.isShapeFullCube(getBlock().getDefaultState().getCollisionShape(context.getWorld(), context.getBlockPos()))
                && !BlockHardness.isPortable(getBlock().getDefaultState());
        if (isHungry || ((TickedUsage)context.getPlayer()).sandek$getLastUsedTicks() <= context.getWorld().getGameRules().getInt(SandekGameRules.ITEM_USE_COOLDOWN))
            cir.setReturnValue(ActionResult.PASS);
    }

    @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;emitGameEvent(Lnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/event/GameEvent$Emitter;)V"))
    private void sandek$onPlaceFinished(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> cir, @Local World world, @Local PlayerEntity playerEntity) {
        ((TickedUsage) playerEntity).sandek$resetLastUsedTicks();
        if (!playerEntity.isCreative() && !BlockHardness.isPortable(getBlock().getDefaultState()))
            playerEntity.addExhaustion(BlockHardness.get(getBlock().getDefaultState(), world, context.getBlockPos()));

        if (!world.isClient) {
            CompletableFuture.runAsync(() -> ZombieEventHandler.onBlockPlaced((ServerWorld) world, playerEntity, 16), world.getServer());
        }
    }
}
