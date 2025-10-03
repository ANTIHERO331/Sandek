package net.sandek.entity.player;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.sandek.main.Sandek;

import java.util.UUID;

public class PlayerStats {
    private final PlayerEntity player;
    private final UUID playerUuid;

    public PlayerStats(PlayerEntity player) {
        this.player = player;
        playerUuid = this.player.getUuid();
    }

    public float getMaxHealth() {
        return Math.min(20, 6 + 2 * Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));
    }

    public float getMaxArmor() {
        return Math.min(20, 6 + 2 * Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));
    }

    public float getMaxOxygen() {
        return Math.min(10, 3 + Math.max(0, MathHelper.floor(player.experienceLevel / 5f)));
    }

    public UUID getPlayerUuid() {
        return playerUuid;
    }

    public boolean checkUuid(UUID playerUuid) {
        return this.playerUuid.equals(playerUuid);
    }
}
