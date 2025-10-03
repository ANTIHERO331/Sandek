package net.sandek.mixin.item;

import net.minecraft.item.ToolMaterials;
import net.sandek.item.tool.ExtraToolMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ToolMaterials.class)
public abstract class ToolMaterialsMixin {
    @Inject(method = "getDurability", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$modifyDurability(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(ExtraToolMaterials.VanillaDurabilityModify.apply((ToolMaterials) (Object) this));
    }
}
