package net.sandek.mixin.item;

import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ShieldItem;
import net.sandek.item.Parryable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ShieldItem.class)
public abstract class ShieldItemMixin extends Item implements Parryable {
    public ShieldItemMixin(Settings settings) {
        super(settings);
    }
}
