package net.sandek.entity.player;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;

import java.util.Objects;

public class PlayerLevelBonusManager {
    public static <V> void checkApply(PlayerEntity player, BonusEntry<V> bonus) {
        var v = bonus.access(player);
        if (!Objects.equals(v, bonus.preview(v))) {
            bonus.apply(player);
        }
    }

    public void writeNbt(NbtCompound nbt) {

    }

    public void readNbt(NbtCompound nbt) {

    }
}
