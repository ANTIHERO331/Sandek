package net.sandek.mixin.server;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.World;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.block.BlockHarvestLevels;
import net.sandek.block.RemappedHardnesses;
import net.sandek.block.entity.CampfireTickingHandler;
import net.sandek.crafting.CraftingHandler;
import net.sandek.crafting.ItemDifficulty;
import net.sandek.crafting.RecipeProperties;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.item.fuel.SandekFuels;
import net.sandek.item.property.GemXpRewards;
import net.sandek.main.Sandek;
import net.sandek.main.init.StackLimits;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @Shadow @Nullable public abstract ServerWorld getWorld(RegistryKey<World> key);

    @Shadow private Profiler profiler;

    @Inject(method = "loadWorld", at = @At(value = "TAIL"))
    private void sandek$loadCustom(CallbackInfo ci) {
        Sandek.LOGGER.info("Loading sandek world modification");
        long time = System.currentTimeMillis();

        ServerWorld world = getWorld(World.OVERWORLD);
        RemappedHardnesses.load(() -> {});
        StackLimits.load();
        BlockHarvestLevels.load();
        RecipeProperties.load();
        ItemDifficulty.load(world);
        GemXpRewards.load();
        SandekFuels.load();
        HeatLevels.load();
        CampfireTickingHandler.load();

        Sandek.LOGGER.info("Sandek world modification loaded in {}ms", System.currentTimeMillis() - time);
    }

    @Inject(method = "shutdown", at = @At(value = "TAIL"))
    private void sandek$unloadCustom(CallbackInfo ci) {
        Sandek.LOGGER.info("Unloading sandek world modification");

        RemappedHardnesses.unload();
        StackLimits.unload();
        BlockHarvestLevels.unload();
        RecipeProperties.unload();
        ItemDifficulty.unload();
        GemXpRewards.unload();
        HeatLevels.unload();
        CampfireTickingHandler.unload();

        Sandek.LOGGER.info("Sandek world modification unloaded");
    }
}
