package net.sandek.mixin.block.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.sandek.api.LeveledFurnace;
import net.sandek.crafting.RecipeProperties;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.main.Sandek;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin extends LockableContainerBlockEntity implements SidedInventory, RecipeUnlocker, RecipeInputProvider, LeveledFurnace {
    @Shadow
    private static boolean canAcceptRecipeOutput(DynamicRegistryManager registryManager, @Nullable RecipeEntry<?> recipe, DefaultedList<ItemStack> slots, int count) {
        return false;
    }

    @Unique
    private PlayerEntity usingPlayer = null;
    @Unique
    private int furnaceLevel;

    private AbstractFurnaceBlockEntityMixin(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE", ordinal = 0, target = "Lnet/minecraft/block/entity/AbstractFurnaceBlockEntity;canAcceptRecipeOutput(Lnet/minecraft/registry/DynamicRegistryManager;Lnet/minecraft/recipe/RecipeEntry;Lnet/minecraft/util/collection/DefaultedList;I)Z"))
    private static boolean sandek$canStartBurn(DynamicRegistryManager registryManager, @Nullable RecipeEntry<?> recipe, DefaultedList<ItemStack> slots, int count,
                                             @Local(argsOnly = true) AbstractFurnaceBlockEntity blockEntity,
                                             @Local(name = "itemStack") ItemStack fuelStack) {
        if (recipe == null) return false;
        int furnaceLevel = ((LeveledFurnace) blockEntity).getFurnaceLevelInternal();
        int recipeLevel = RecipeProperties.getCookingRecipeLevel(recipe.id());
        int fuelHeatLevel = HeatLevels.get(slots.get(1).getItem());
        boolean match = recipeLevel <= furnaceLevel && recipeLevel <= fuelHeatLevel;
        Sandek.LOGGER.info("furnaceLevel: {}", furnaceLevel);
        Sandek.LOGGER.info("recipeLevel: {}", recipeLevel);
        Sandek.LOGGER.info("fuelHeatLevel: {}", fuelHeatLevel);

        return match && canAcceptRecipeOutput(registryManager, recipe, slots, count);
    }

    @Override
    public void setFurnaceLevelInternal(int furnaceLevel) {
        this.furnaceLevel = furnaceLevel;
    }

    @Override
    public int getFurnaceLevelInternal() {
        return furnaceLevel;
    }

    @Override
    public PlayerEntity getUsingPlayer() {
        return usingPlayer;
    }

    @Override
    public void setUsingPlayer(PlayerEntity usingPlayer) {
        this.usingPlayer = usingPlayer;
    }
}
