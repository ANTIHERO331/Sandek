package net.sandek.entity.player;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.util.math.MathHelper;
import net.sandek.component.NutritionComponent;
import net.sandek.entity.effect.SandekStatusEffects;

public class NutritionManager {
    public static final float MAX_WATER = 300;
    public static final int MAX_VITAMIN = 160, MAX_CELLULOSE = 160, MAX_PROTEIN = 160;
    public static final float MAX_GLYCEMIA = 480;
    private float exhaustion = 0;
    private float water = 200; // unit: 0.1L
    private int vitamin = 20;
    private int cellulose = 0;
    private int protein = 40;
    private float glycemia = 160; // normal: [40,320), low: [0,40), high: [320,480]

    public void replenish(NutritionComponent foodNutritions) {
        water = Math.min(water + foodNutritions.water(), MAX_WATER);
        vitamin = Math.min(vitamin + foodNutritions.vitamin(), MAX_VITAMIN);
        cellulose = Math.min(cellulose + foodNutritions.cellulose(), MAX_CELLULOSE);
        protein = Math.min(protein + foodNutritions.protein(), MAX_PROTEIN);
        glycemia = Math.min(glycemia + foodNutritions.sugar(), MAX_GLYCEMIA);
    }

    public void update(PlayerEntity player) {
        if (player.isCreative() || player.isSpectator()) return;

        water -= 0.002f;
        glycemia -= 0.005f;
        if (water < 0) water = 0;
        if (glycemia < 0) glycemia = 0;

        if (exhaustion > 4.0f) {
            exhaustion -= 4.0f;

            vitamin = Math.max(vitamin - 1, 0);
            cellulose = Math.max(cellulose - 1, 0);
            protein = Math.max(protein - 1, 0);

            glycemia = Math.max(glycemia - 0.1f, 0);
        }

        if (!player.getWorld().isClient) tryApplyNutritionEffects(player);
    }

    public void tryApplyNutritionEffects(PlayerEntity player) {
        if (player.getHungerManager().getFoodLevel() <= 0 && player.getHungerManager().getSaturationLevel() <= 0) return;

        if (glycemia < 40) {
            StatusEffectInstance weaknessEffect = new StatusEffectInstance(StatusEffects.WEAKNESS, 400,
                    MathHelper.floor(4 - Math.max(0, glycemia / 10)));
            if (!player.hasStatusEffect(StatusEffects.WEAKNESS))
                player.addStatusEffect(weaknessEffect);
        }

        if (glycemia >= 320) {
            StatusEffectInstance diabetesEffect = new StatusEffectInstance(SandekStatusEffects.HYPERGLYCEMIA, 400, 0, false, false, true);
            if (!player.hasStatusEffect(SandekStatusEffects.HYPERGLYCEMIA)) {
                player.addStatusEffect(diabetesEffect);
            }
        }

        if (cellulose >= 100 && (player.getHungerManager().getSaturationLevel() > 0 || player.getHungerManager().getFoodLevel() > 0)) {
            StatusEffectInstance regenerationEffect =
                    new StatusEffectInstance(StatusEffects.REGENERATION, 400, MathHelper.floor((cellulose - 60) / 25f), false, false, true);
            if (!player.hasStatusEffect(StatusEffects.REGENERATION)) player.addStatusEffect(regenerationEffect);
        }

        if (vitamin >= 120 && (player.getHungerManager().getSaturationLevel() > 0 || player.getHungerManager().getFoodLevel() > 0)) {
            StatusEffectInstance strengthEffect =
                    new StatusEffectInstance(StatusEffects.STRENGTH, 400, 2, false, false, true);
            if (!player.hasStatusEffect(StatusEffects.STRENGTH)) player.addStatusEffect(strengthEffect);
        }

        int slownessAmplifier;
        if (water < 2) slownessAmplifier = 4;
        else if (water < 4) slownessAmplifier = 3;
        else if (water < 6) slownessAmplifier = 2;
        else if (water < 8) slownessAmplifier = 1;
        else if (water < 10) slownessAmplifier = 0;
        else slownessAmplifier = -1;

        if (slownessAmplifier != -1) {
            StatusEffectInstance slownessEffect = new StatusEffectInstance(StatusEffects.SLOWNESS, 800, slownessAmplifier, false, false, true);
            if (!player.getStatusEffects().contains(slownessEffect)) {
                player.addStatusEffect(slownessEffect);
            }
        }
    }

    public void writeNbt(NbtCompound nbt) {
        nbt.putFloat("water", water);
        nbt.putInt("vitamin", vitamin);
        nbt.putInt("cellulose", cellulose);
        nbt.putInt("protein", protein);
        nbt.putFloat("glycemia", glycemia);
    }

    public void readNbt(NbtCompound nbt) {
        if (nbt.contains("foodLevel", NbtElement.NUMBER_TYPE)) {
            water = nbt.getFloat("water");
            vitamin = nbt.getInt("vitamin");
            cellulose = nbt.getInt("cellulose");
            protein = nbt.getInt("protein");
            glycemia = nbt.getFloat("glycemia");
        }
    }

    public float getWater() {
        return water;
    }

    public void setWater(float water) {
        this.water = water;
    }

    public void addWater(float amount) {
        this.water += amount;
    }

    public int getVitamin() {
        return vitamin;
    }

    public void setVitamin(int vitamin) {
        this.vitamin = vitamin;
    }

    public void addVitamin(int amount) {
        this.vitamin += amount;
    }

    public int getCellulose() {
        return cellulose;
    }

    public void setCellulose(int cellulose) {
        this.cellulose = cellulose;
    }

    public void addCellulose(int amount) {
        this.cellulose += amount;
    }

    public int getProtein() {
        return protein;
    }

    public void setProtein(int protein) {
        this.protein = protein;
    }

    public void addProtein(int amount) {
        this.protein += amount;
    }

    public float getGlycemia() {
        return glycemia;
    }

    public void setGlycemia(float glycemia) {
        this.glycemia = glycemia;
    }

    public void addGlycemia(float amount) {
        this.glycemia += amount;
    }

    public float getExhaustion() {
        return exhaustion;
    }

    public void setExhaustion(float exhaustion) {
        this.exhaustion = exhaustion;
    }

    public void addExhaustion(float exhaustion) {
        this.exhaustion = Math.min(this.exhaustion + exhaustion, 10.0f);
    }
}
