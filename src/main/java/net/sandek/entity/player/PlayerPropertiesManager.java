package net.sandek.entity.player;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.sandek.api.HungerAccessor;
import net.sandek.main.Sandek;

import java.util.UUID;

public class PlayerPropertiesManager {
    public static final String MAX_HEALTH_KEY = "MaxHealth";
    public static final String MAX_HUNGER_KEY = "MaxHunger";
    public static final String MAX_SATURATION_KEY = "MaxSaturation";
    private final PlayerEntity player;
    private final World world;
    private final UUID playerUuid;
    private final int entityId;
    private float maxHealth;
    private int maxHunger;
    private int maxSaturation;
    private int cachedExperienceLevel = -1;

    public PlayerPropertiesManager(PlayerEntity player) {
        this.player = player;
        this.world = this.player.getWorld();
        this.playerUuid = this.player.getUuid();
        this.entityId = this.player.getId();
        initBaseValue();
    }

    public void initBaseValue() {
        int f = calcBaseValue();
        this.maxHealth = f;
        this.maxHunger = f;
        this.maxSaturation = f;
    }

    public void writeNbt(NbtCompound nbt) {
        nbt.putFloat(MAX_HEALTH_KEY, maxHealth);
        nbt.putByte(MAX_HUNGER_KEY, (byte) maxHunger);
        nbt.putByte(MAX_SATURATION_KEY, (byte) maxSaturation);
    }

    public void readNbt(NbtCompound nbt) {
        maxHealth = nbt.getFloat(MAX_HEALTH_KEY);
        maxHunger = nbt.getByte(MAX_HUNGER_KEY);
        maxSaturation = nbt.getByte(MAX_SATURATION_KEY);
    }

    public void updateProperties(int experienceLevel) {
        if (cachedExperienceLevel != experienceLevel) {
            cachedExperienceLevel = experienceLevel;

            HungerManager hungerManager = player.getHungerManager();

            if (cachedExperienceLevel % 5 == 0) {
                int iterator = Math.max(0, MathHelper.floor(cachedExperienceLevel / 5f));
                int calculated = calcBaseValue() + 2 * iterator;
                this.maxHealth = calculated;
                this.maxHunger = calculated;
                this.maxSaturation = calculated;

                var healthAttribute = player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                if (healthAttribute != null) {
                    healthAttribute.setBaseValue(maxHealth);
                    if (player.getHealth() > player.getMaxHealth())
                        player.damage(world.getDamageSources().generic(), player.getHealth() - getMaxHealth());
                }
                ((HungerAccessor) hungerManager).setMaxHunger(maxHunger);
                if (hungerManager.getFoodLevel() > maxHunger) {
                    hungerManager.setFoodLevel(maxHunger);
                }
                if (hungerManager.getSaturationLevel() > maxSaturation) {
                    hungerManager.setSaturationLevel(maxSaturation);
                }
            }

            var attackDamageAttribute = player.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE);
            Identifier attributeModifierId = Identifier.of(Sandek.ID, "attack_damage_addition");
            if (attackDamageAttribute != null) {
                attackDamageAttribute.removeModifier(attributeModifierId);
                attackDamageAttribute.addPersistentModifier(
                        new EntityAttributeModifier(attributeModifierId, 0.05 * cachedExperienceLevel, EntityAttributeModifier.Operation.ADD_VALUE));
            }

            if (player instanceof ServerPlayerEntity serverPlayerEntity) {
                serverPlayerEntity.networkHandler.sendPacket(new HealthUpdateS2CPacket(player.getHealth(), hungerManager.getFoodLevel(), hungerManager.getSaturationLevel()));
            }
        }
    }

    public float getMaxHealth() {
        return Math.min(20, maxHealth);
    }

    public UUID getPlayerUuid() {
        return playerUuid;
    }

    public boolean checkUuid(UUID playerUuid) {
        return this.playerUuid.equals(playerUuid);
    }

    public boolean checkId(int entityId) {
        return this.entityId == entityId;
    }

    private int calcBaseValue() {
        return 6 + (3 - world.getDifficulty().getId()) * 2;
    }
}
