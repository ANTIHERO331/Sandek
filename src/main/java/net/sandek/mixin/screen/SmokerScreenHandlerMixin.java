package net.sandek.mixin.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.screen.AbstractFurnaceScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.SmokerScreenHandler;
import net.minecraft.screen.slot.FurnaceFuelSlot;
import net.sandek.item.fuel.HeatLevels;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SmokerScreenHandler.class)
public abstract class SmokerScreenHandlerMixin extends AbstractFurnaceScreenHandler {
    private SmokerScreenHandlerMixin(ScreenHandlerType<?> type, RecipeType<? extends AbstractCookingRecipe> recipeType, RecipeBookCategory category, int syncId, PlayerInventory playerInventory) {
        super(type, recipeType, category, syncId, playerInventory);
    }

    @Inject(method = "<init>(ILnet/minecraft/entity/player/PlayerInventory;Lnet/minecraft/inventory/Inventory;Lnet/minecraft/screen/PropertyDelegate;)V", at = @At("CTOR_HEAD"))
    private void sandek$onSmokerInit(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate, CallbackInfo ci) {
        this.slots.set(1, new FurnaceFuelSlot(this, inventory, 1, 56, 53) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return super.canInsert(stack) && HeatLevels.get(stack.getItem()) <= 2;
            }
        });
    }
}
