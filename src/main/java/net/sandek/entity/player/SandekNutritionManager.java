package net.sandek.entity.player;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.PotionItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import net.sandek.item.SandekItems;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static net.minecraft.item.Items.*;

public class SandekNutritionManager {
    public static final float MAX_WATER = 300;
    public static final int MAX_VITAMIN = 160, MAX_CELLULOSE = 160, MAX_PROTEIN = 160;
    public static final float MAX_GLYCEMIA = 480;
    private static final Map<Item, FoodNutritions> FOOD_NUTRITIONS = Maps.newHashMap();
    private float exhaustion = 0;
    private float water = 200; // unit: 0.1L
    private int vitamin = 20;
    private int cellulose = 0;
    private int protein = 40;
    private float glycemia = 160; // normal: [80,240), low: [0,80), high: [240,480]
    private int celluloseCheckTickTimer = 0;
    private int vitaminCheckTickTimer = 0;

    public static void bootstrap() {}

    public static FoodNutritions getNutritions(Item item) {
        return FOOD_NUTRITIONS.get(item);
    }

    private static void add(Item item, float water, int vitamin, int cellulose, int protein, int sugar) {
        addNutritions(item, new FoodNutritions(water, vitamin, cellulose, protein, sugar));
    }

    public static void addNutritions(Item item, FoodNutritions foodNutritions) {
        FOOD_NUTRITIONS.put(item, foodNutritions);
    }

    public static void addMeat(Item item, int protein) {
        add(item, 0, 2, 0, protein, 0);
    }

    public static void addFruit(Item item, float water, int vitamin, int cellulose, int sugar) {
        add(item, water, vitamin, cellulose, 0, sugar);
    }

    public static void addVegetable(Item item, float water, int vitamin, int cellulose, int protein, int sugar) {
        add(item, water, vitamin, cellulose, protein, sugar);
    }

    public static void addWater(Item item, float water) {
        add(item, 0, 0, 0, 0, 0);
    }

    static {
        addFruit(APPLE, 1.6f, 20, 8, 10);
        add(BAKED_POTATO, 0.3f, 4, 16, 12, 0);
        addMeat(BEEF, 80);
        add(BEETROOT, 1.2f, 30, 10, 0, 30);
        add(BEETROOT_SOUP, 3.6f, 90, 30, 0, 90);
        add(BREAD, 0, 0, 8, 0, 8);
        add(CARROT, 0.8f, 24, 10, 0, 2);
        addMeat(CHICKEN, 80);
        addFruit(CHORUS_FRUIT, 2.0f, 0, 40, 20);
        add(SandekItems.MILK_BOWL, 1.3f, 0, 0, 80, 0);
        addWater(SandekItems.WATER_BOWL, 3.333f);

        Registries.ITEM.forEach(item -> {
            if (item instanceof PotionItem) addWater(item, 3.333f);
        });
    }

    public void replenish(FoodNutritions foodNutritions) {
        water = Math.min(water + foodNutritions.water(), MAX_WATER);
        vitamin = Math.min(vitamin + foodNutritions.vitamin(), MAX_VITAMIN);
        cellulose = Math.min(cellulose + foodNutritions.cellulose(), MAX_CELLULOSE);
        protein = Math.min(protein + foodNutritions.protein(), MAX_PROTEIN);
        glycemia = Math.min(glycemia + foodNutritions.sugar(), MAX_GLYCEMIA);
    }

    public void update(PlayerEntity player) {
        updateTimers();
        water -= 0.002f;
        if (water < 0) water = 0;

        if (exhaustion > 4.0f) {
            exhaustion -= 4.0f;

            vitamin = Math.max(vitamin - 1, 0);
            cellulose = Math.max(cellulose - 1, 0);
            protein = Math.max(protein - 1, 0);

            glycemia = Math.max(glycemia - 0.1f, 0);
        }

        applyNutritionEffects(player);
    }

    public void applyNutritionEffects(PlayerEntity player) {
        if (glycemia < 80) {
            StatusEffectInstance weaknessEffect = new StatusEffectInstance(StatusEffects.WEAKNESS, 1600,
                    MathHelper.floor(8 - Math.max(0, glycemia / 10)));
            if (!player.hasStatusEffect(StatusEffects.WEAKNESS))
                player.addStatusEffect(weaknessEffect);
        }

        if (glycemia >= 240) {
        }

        if (cellulose >= 80 && (player.getHungerManager().getSaturationLevel() > 0 || player.getHungerManager().getFoodLevel() > 0)) {
            if (celluloseCheckTickTimer >= 1600) {
                celluloseCheckTickTimer = 0;
                StatusEffectInstance regenerationEffect =
                        new StatusEffectInstance(StatusEffects.REGENERATION, 1600, (cellulose - 80) / 16, false, false, true);
                if (!player.hasStatusEffect(StatusEffects.REGENERATION)) player.addStatusEffect(regenerationEffect);
            }
        }

        if (vitamin >= 120 && (player.getHungerManager().getSaturationLevel() > 0 || player.getHungerManager().getFoodLevel() > 0)) {
            if (vitaminCheckTickTimer >= 1600) {
                vitaminCheckTickTimer = 0;
                StatusEffectInstance strengthEffect =
                        new StatusEffectInstance(StatusEffects.STRENGTH, 1600, 2, false, false, true);
                if (!player.hasStatusEffect(StatusEffects.STRENGTH)) player.addStatusEffect(strengthEffect);
            }
        }
    }

    private void updateTimers() {
        if (cellulose >= 80) celluloseCheckTickTimer++;
        if (vitamin >= 120) vitaminCheckTickTimer++;
    }

    public void writeNbt(NbtCompound nbt) {
        nbt.putFloat("water", water);
        nbt.putInt("vitamin", vitamin);
        nbt.putInt("cellulose", cellulose);
        nbt.putInt("protein", protein);
        nbt.putFloat("glycemia", glycemia);

        nbt.putInt("celluloseCheckTickTimer", celluloseCheckTickTimer);
        nbt.putInt("vitaminCheckTickTimer", vitaminCheckTickTimer);
    }

    public void readNbt(NbtCompound nbt) {
        if (nbt.contains("foodLevel", NbtElement.NUMBER_TYPE)) {
            water = nbt.getFloat("water");
            vitamin = nbt.getInt("vitamin");
            cellulose = nbt.getInt("cellulose");
            protein = nbt.getInt("protein");
            glycemia = nbt.getFloat("glycemia");

            celluloseCheckTickTimer = nbt.getInt("celluloseCheckTickTimer");
            vitaminCheckTickTimer = nbt.getInt("vitaminCheckTickTimer");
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

    public record FoodNutritions(float water, int vitamin, int cellulose, int protein, int sugar) {
        public static final Codec<FoodNutritions> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.FLOAT.optionalFieldOf("water", 0.0f).forGetter(FoodNutritions::water),
                Codecs.POSITIVE_INT.optionalFieldOf("vitamin", 0).forGetter(FoodNutritions::vitamin),
                Codecs.POSITIVE_INT.optionalFieldOf("cellulose", 0).forGetter(FoodNutritions::cellulose),
                Codecs.POSITIVE_INT.optionalFieldOf("protein", 0).forGetter(FoodNutritions::protein),
                Codecs.POSITIVE_INT.optionalFieldOf("sugar", 0).forGetter(FoodNutritions::sugar)
        ).apply(instance, FoodNutritions::new));

        public void appendTooltip(List<Text> tooltip, boolean graphical) {
            int waterCount = (int) (water / 0.1f);
            int vitaminCount = (int) (vitamin / 0.1f);
            int celluloseCount = (int) (cellulose / 0.1f);
            int proteinCount = (int) (protein / 0.1f);
            int glycemiaCount = (int) (sugar / 0.1f);

            if (water > 0)
                tooltip.add(graphical ? Text.literal(String.join("", Collections.nCopies(waterCount <= 10 ? waterCount : 4, "\u00a0"))) : getWaterTooltip(this));
            if (vitamin > 0)
                tooltip.add(graphical ? Text.literal(String.join("", Collections.nCopies(vitaminCount <= 10 ? vitaminCount : 4, "\u00a0"))) : getVitaminTooltip(this));
            if (cellulose > 0)
                tooltip.add(graphical ? Text.literal(String.join("", Collections.nCopies(celluloseCount <= 10 ? celluloseCount : 4, "\u00a0"))) : getCelluloseTooltip(this));
            if (protein > 0)
                tooltip.add(graphical ? Text.literal(String.join("", Collections.nCopies(proteinCount <= 10 ? proteinCount : 4, "\u00a0"))) : getProteinTooltip(this));
            if (sugar > 0)
                tooltip.add(graphical ? Text.literal(String.join("", Collections.nCopies(glycemiaCount <= 10 ? glycemiaCount : 4, "\u00a0"))) : getSugarTooltip(this));
        }

        public static Text getWaterTooltip(FoodNutritions foodNutritions) {
            return Text.translatable("sandek.nutrition.water", foodNutritions.water).formatted(Formatting.GOLD);
        }

        public static Text getVitaminTooltip(FoodNutritions foodNutritions) {
            return Text.translatable("sandek.nutrition.water", foodNutritions.vitamin).formatted(Formatting.GOLD);
        }

        public static Text getCelluloseTooltip(FoodNutritions foodNutritions) {
            return Text.translatable("sandek.nutrition.water", foodNutritions.cellulose).formatted(Formatting.GOLD);
        }

        public static Text getProteinTooltip(FoodNutritions foodNutritions) {
            return Text.translatable("sandek.nutrition.water", foodNutritions.protein).formatted(Formatting.GOLD);
        }

        public static Text getSugarTooltip(FoodNutritions foodNutritions) {
            return Text.translatable("sandek.nutrition.water", foodNutritions.sugar).formatted(Formatting.GOLD);
        }
    }
}
