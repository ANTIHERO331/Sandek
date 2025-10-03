package net.sandek.mixin.server.network;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.crafting.CraftingHandler;
import net.sandek.mixin.entity.player.PlayerEntityMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin extends PlayerEntityMixin {
    private ServerPlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void sandek$tickCraftingHandler(CallbackInfo ci) {
        CraftingHandler craftingHandler = getCraftingHandler();

        if (craftingHandler.canTickCycle()) {
            craftingHandler.tickCycle();
            this.addExhaustion(0.002f);
        }

        HungerManager manager = getHungerManager();
        if (craftingHandler.getCraftingFlag() && manager.getFoodLevel() <= 0 && manager.getSaturationLevel() <= 0) {
            craftingHandler.pauseCycle();
        }

        if (!craftingHandler.getCraftingFlag()) {
            craftingHandler.stopCycle();
        }
    }

    @Inject(method = "onHandledScreenClosed", at = @At("TAIL"))
    private void sandek$handleClosing(CallbackInfo ci) {
        if (this.currentScreenHandler instanceof PlayerScreenHandler handler) {
            getCraftingHandler().onScreenHandlerClose(handler);
        }
    }
}
