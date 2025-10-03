package net.sandek.api;

import net.minecraft.entity.player.PlayerEntity;

public interface LeveledFurnace {
    int getFurnaceLevelInternal();

    void setFurnaceLevelInternal(int furnaceLevel);

    PlayerEntity getUsingPlayer();

    void setUsingPlayer(PlayerEntity usingPlayer);
}
