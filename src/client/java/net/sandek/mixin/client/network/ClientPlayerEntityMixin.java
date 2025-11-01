package net.sandek.mixin.client.network;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.sandek.api.HungerAccessor;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.entity.player.NutritionManager;
import net.sandek.entity.player.PlayerPropertyManager;
import net.sandek.network.payload.s2c.FoodNutritionPayload;
import net.sandek.network.payload.s2c.PlayerPropertyUpdatePayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin extends AbstractClientPlayerEntity {
    public ClientPlayerEntityMixin(ClientWorld world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sandek$initReceiver(CallbackInfo ci) {
        ClientPlayNetworking.registerGlobalReceiver(FoodNutritionPayload.ID, (payload, context) -> {
            PlayerDataAccessor player = (PlayerDataAccessor) this;
            NutritionManager nutritionManager = player.getNutritionManager();
            nutritionManager.setWater(payload.water());
            nutritionManager.setVitamin(payload.vitamin());
            nutritionManager.setCellulose(payload.cellulose());
            nutritionManager.setProtein(payload.protein());
            nutritionManager.setGlycemia(payload.glycemia());
        });
        ClientPlayNetworking.registerGlobalReceiver(PlayerPropertyUpdatePayload.ID, (payload, context) -> {
            HungerAccessor hungerManager = (HungerAccessor) getHungerManager();
            PlayerPropertyManager propertyManager = ((PlayerDataAccessor) this).getPropertyManager();
            hungerManager.setMaxFoodValue(payload.maxFoodValue());
            hungerManager.setMaxExhaustion(payload.maxExhaustion());
            propertyManager.setBaseBlockReach(payload.baseBlockReach());
            propertyManager.setBaseEntityReach(payload.baseEntityReach());
        });
    }

    @ModifyReturnValue(method = "canSprint", at = @At("TAIL"))
    private boolean sandek$canSprint(boolean original) {
        return this.hasVehicle() || this.getHungerManager().getFoodLevel() > 0 || getHungerManager().getSaturationLevel() > 0 || this.getAbilities().allowFlying;
    }
}
