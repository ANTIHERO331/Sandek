package net.sandek.mixin.screen;

import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.sandek.crafting.RecipeProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;

@Mixin(CraftingScreenHandler.class)
public abstract class CraftingScreenHandlerMixin {
    @ModifyVariable(method = "updateResult", at = @At("STORE"), name = "optional")
    private static Optional<RecipeEntry<CraftingRecipe>> sandek$checkRemovalRecipe(Optional<RecipeEntry<CraftingRecipe>> value) {
        if (value.isEmpty() || RecipeProperties.isRemoved(value.get())) return Optional.empty();
        else return value;
    }
}
