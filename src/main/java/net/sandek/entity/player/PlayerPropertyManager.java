package net.sandek.entity.player;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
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
import net.sandek.network.payload.s2c.PlayerPropertyUpdatePayload;

import java.util.UUID;

public class PlayerPropertyManager {
    public static final String MAX_HEALTH_KEY = "MaxHealth";
    /**
     * Max food value determines both hunger and saturation level.
     */
    public static final String MAX_FOOD_VALUE_KEY = "MaxFoodValue";
    public static final String MAX_EXHAUSTION_KEY = "MaxExhaustion";
    public static final String BASE_BLOCK_REACH_KEY = "BaseBlockReach";
    public static final String BASE_ENTITY_REACH_KEY = "BaseEntityReach";
    private final PlayerEntity player;
    private final World world;
    private final UUID playerUuid;
    private final int entityId;
    private int cachedExperienceLevel = -1;
    private float maxHealth;
    private int maxFoodValue;
    private float maxExhaustion;
    private double baseBlockReach;
    private double baseEntityReach;

    public PlayerPropertyManager(PlayerEntity player) {
        this.player = player;
        this.world = this.player.getWorld();
        this.playerUuid = this.player.getUuid();
        this.entityId = this.player.getId();
        initBaseValue();
    }

    public void initBaseValue() {
        int f = calcBaseValue();
        this.maxHealth = f;
        this.maxFoodValue = f;
        this.maxExhaustion = 1.2f + (3 - world.getDifficulty().getId()) * 0.4f;
        this.baseBlockReach = 2.8 + (3 - world.getDifficulty().getId()) * 0.57;
        this.baseEntityReach = 1.6 + (3 - world.getDifficulty().getId()) * 0.57;
    }

    public void writeNbt(NbtCompound nbt) {
        nbt.putFloat(MAX_HEALTH_KEY, maxHealth);
        nbt.putByte(MAX_FOOD_VALUE_KEY, (byte) maxFoodValue);
        nbt.putFloat(MAX_EXHAUSTION_KEY, maxExhaustion);
        nbt.putDouble(BASE_BLOCK_REACH_KEY, baseBlockReach);
        nbt.putDouble(BASE_ENTITY_REACH_KEY, baseEntityReach);
    }

    public void readNbt(NbtCompound nbt) {
        maxHealth = nbt.getFloat(MAX_HEALTH_KEY);
        maxFoodValue = nbt.getByte(MAX_FOOD_VALUE_KEY);
        maxExhaustion = nbt.getFloat(MAX_EXHAUSTION_KEY);
        baseBlockReach = nbt.getDouble(BASE_BLOCK_REACH_KEY);
        baseEntityReach = nbt.getDouble(BASE_ENTITY_REACH_KEY);
    }

    public void updateProperties(int experienceLevel) {
        if (cachedExperienceLevel == -1 || cachedExperienceLevel != experienceLevel) {
            cachedExperienceLevel = experienceLevel;

            HungerManager hungerManager = player.getHungerManager();

            int iterator = Math.max(0, MathHelper.floor(cachedExperienceLevel / 5f));
            int calculated = Math.min(20, calcBaseValue() + 2 * iterator);
            this.maxHealth = calculated;
            this.maxFoodValue = calculated;
            this.maxExhaustion = Math.min(4.0f, 1.2f + 0.4f * ((3 - world.getDifficulty().getId()) + iterator));
            this.baseBlockReach = 2.8 + Math.min(cachedExperienceLevel, 100) * 0.02;
            this.baseEntityReach = 1.6 + Math.min(cachedExperienceLevel, 100) * 0.02;

            var healthAttribute = player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
            if (healthAttribute != null) {
                healthAttribute.setBaseValue(maxHealth);
                if (player.getHealth() > player.getMaxHealth())
                    player.damage(world.getDamageSources().generic(), player.getHealth() - getMaxHealth());
            }
            var hungerAccessor = (HungerAccessor) hungerManager;
            hungerAccessor.setMaxFoodValue(maxFoodValue);
            hungerAccessor.setMaxExhaustion(maxExhaustion);

            if (hungerManager.getFoodLevel() > maxFoodValue) {
                hungerManager.setFoodLevel(maxFoodValue);
            }
            if (hungerManager.getSaturationLevel() > maxFoodValue) {
                hungerManager.setSaturationLevel(maxFoodValue);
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
                updateToClientPlayer(serverPlayerEntity);
            }
        }
    }

    private void updateToClientPlayer(ServerPlayerEntity serverPlayer) {
        ServerPlayNetworking.send(serverPlayer, new PlayerPropertyUpdatePayload((byte) maxFoodValue, maxExhaustion, baseBlockReach, baseEntityReach));
    }

    public double getBaseBlockReach() {
        return baseBlockReach;
    }

    public void setBaseBlockReach(double baseBlockReach) {
        this.baseBlockReach = baseBlockReach;
    }

    public double getBaseEntityReach() {
        return baseEntityReach;
    }

    public void setBaseEntityReach(double baseEntityReach) {
        this.baseEntityReach = baseEntityReach;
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
