package net.sandek.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.dynamic.Codecs;

import java.util.Collections;
import java.util.List;

public record NutritionComponent(float water, int vitamin, int cellulose, int protein, int sugar) {
    public static final NutritionComponent DEFAULT = new NutritionComponent(0, 0, 0, 0, 0);
    public static final Codec<NutritionComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.FLOAT.optionalFieldOf("water", 0.0f).forGetter(NutritionComponent::water),
            Codecs.POSITIVE_INT.optionalFieldOf("vitamin", 0).forGetter(NutritionComponent::vitamin),
            Codecs.POSITIVE_INT.optionalFieldOf("cellulose", 0).forGetter(NutritionComponent::cellulose),
            Codecs.POSITIVE_INT.optionalFieldOf("protein", 0).forGetter(NutritionComponent::protein),
            Codecs.POSITIVE_INT.optionalFieldOf("sugar", 0).forGetter(NutritionComponent::sugar)
    ).apply(instance, NutritionComponent::new));
    public static final PacketCodec<RegistryByteBuf, NutritionComponent> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.FLOAT,
            NutritionComponent::water,
            PacketCodecs.VAR_INT,
            NutritionComponent::vitamin,
            PacketCodecs.VAR_INT,
            NutritionComponent::cellulose,
            PacketCodecs.VAR_INT,
            NutritionComponent::protein,
            PacketCodecs.VAR_INT,
            NutritionComponent::sugar,
            NutritionComponent::new
    );

    public static Builder builder() {
        return new Builder();
    }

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

    public static Text getWaterTooltip(NutritionComponent foodNutritions) {
        return Text.translatable("sandek.nutrition.water", foodNutritions.water).formatted(Formatting.GOLD);
    }

    public static Text getVitaminTooltip(NutritionComponent foodNutritions) {
        return Text.translatable("sandek.nutrition.water", foodNutritions.vitamin).formatted(Formatting.GOLD);
    }

    public static Text getCelluloseTooltip(NutritionComponent foodNutritions) {
        return Text.translatable("sandek.nutrition.water", foodNutritions.cellulose).formatted(Formatting.GOLD);
    }

    public static Text getProteinTooltip(NutritionComponent foodNutrition) {
        return Text.translatable("sandek.nutrition.water", foodNutrition.protein).formatted(Formatting.GOLD);
    }

    public static Text getSugarTooltip(NutritionComponent foodNutrition) {
        return Text.translatable("sandek.nutrition.water", foodNutrition.sugar).formatted(Formatting.GOLD);
    }

    public static class Builder {
        private float water = 0;
        private int vitamin = 0;
        private int cellulose = 0;
        private int protein = 0;
        private int sugar = 0;

        public NutritionComponent build() {
            return new NutritionComponent(water, vitamin, cellulose, protein, sugar);
        }

        public Builder water(float water) {
            this.water = water;
            return this;
        }

        public Builder vitamin(int vitamin) {
            this.vitamin = vitamin;
            return this;
        }

        public Builder cellulose(int cellulose) {
            this.cellulose = cellulose;
            return this;
        }

        public Builder protein(int protein) {
            this.protein = protein;
            return this;
        }

        public Builder sugar(int sugar) {
            this.sugar = sugar;
            return this;
        }
    }
}
