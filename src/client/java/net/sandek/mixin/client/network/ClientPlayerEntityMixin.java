package net.sandek.mixin.client.network;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin extends AbstractClientPlayerEntity {
    public ClientPlayerEntityMixin(ClientWorld world, GameProfile profile) {
        super(world, profile);
    }

    @ModifyReturnValue(method = "canSprint", at = @At("TAIL"))
    private boolean sandek$canSprint(boolean original) {
        return this.hasVehicle() || this.getHungerManager().getFoodLevel() > 0 || getHungerManager().getSaturationLevel() > 0 || this.getAbilities().allowFlying;
    }
}
