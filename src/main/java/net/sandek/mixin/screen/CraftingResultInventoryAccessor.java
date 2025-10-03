package net.sandek.mixin.screen;

import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.screen.PlayerScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PlayerScreenHandler.class)
public interface CraftingResultInventoryAccessor {
    @Accessor("craftingResult")
    CraftingResultInventory getCraftingResult();
}
