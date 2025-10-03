package net.sandek.mixin.item;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.ToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.TagKey;
import net.sandek.api.EffectiveBlocksAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MiningToolItem.class)
public abstract class MiningToolItemMixin extends ToolItem implements EffectiveBlocksAccessor {
    @Unique
    private TagKey<Block> sandek$effectiveBlocks;

    public MiningToolItemMixin(ToolMaterial material, Settings settings) {
        super(material, settings);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sandek$hookArg(ToolMaterial material, TagKey<Block> effectiveBlocks, Item.Settings settings, CallbackInfo ci) {
        this.sandek$effectiveBlocks = effectiveBlocks;
    }

    @Override
    public TagKey<Block> sandek$getEffectiveBlocks() {
        return sandek$effectiveBlocks;
    }

    @ModifyConstant(method = "postDamageEntity", constant = @Constant(intValue = 2))
    private int sandek$getDamageAmount(int constant) {
        return 200;
    }
}
