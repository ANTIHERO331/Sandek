package net.sandek.mixin.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.ActionResult;
import net.sandek.item.tool.ExtraToolMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShovelItem.class)
public abstract class ShovelItemMixin extends MiningToolItem {
    private ShovelItemMixin(ToolMaterial material, TagKey<Block> effectiveBlocks, Settings settings) {
        super(material, effectiveBlocks, settings);
    }

    @Inject(method = "useOnBlock", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$checkMaterial(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        switch (getMaterial()) {
            case ExtraToolMaterials.FLINT -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.OBSIDIAN -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.OXIDIZED_COPPER -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.RUSTED_IRON -> cir.setReturnValue(ActionResult.PASS);
            default -> {}
        }
    }

    @ModifyConstant(method = "useOnBlock", constant = @Constant(intValue = 1))
    private int sandek$getDamageAmount(int constant) {
        return 100;
    }
}
