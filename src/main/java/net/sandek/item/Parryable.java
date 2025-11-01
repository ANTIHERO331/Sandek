package net.sandek.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public interface Parryable {
    /**
     * @return the decrease rate to damage amount, ranged [0, 1]
     */
    default float getDamageDecreaseRate(Entity attacker) {
        return 1;
    }

    /**
     * @return ranged [0, 50]
     * @see PlayerEntity#getMaxRelativeHeadRotation()
     * @see LivingEntity#getMaxRelativeHeadRotation()
     */
    default float getMaxRelativeHeadRotation() {
        return 15.0f;
    }

    /**
     * @see LivingEntity#isBlocking()
     */
    default int getBlockingDelay(ItemStack stack) {
        return 5;
    }

    default SoundEvent getBlockingSound() {
        return SoundEvents.ITEM_SHIELD_BLOCK;
    }
}
