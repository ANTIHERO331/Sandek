package net.sandek.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.dynamic.Codecs;
import org.apache.commons.compress.utils.Lists;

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

    public static void appendTooltip(ItemStack stack, List<Text> tooltip) {
        NutritionComponent component = stack.get(SandekComponentTypes.NUTRITION);
        if (component != null && (component.water != 0 || component.vitamin != 0 || component.cellulose != 0 || component.protein != 0 || component.sugar != 0)) {
            List<Text> overview = Lists.newArrayList();
            overview.add(Text.translatable("tooltip.sandek.nutrition_overview").styled(style -> style.withColor(0x4CE475)));
            if (component.water != 0) overview.add(getWaterTooltip(component));
            if (component.vitamin != 0) overview.add(getVitaminTooltip(component));
            if (component.cellulose != 0) overview.add(getCelluloseTooltip(component));
            if (component.protein != 0) overview.add(getProteinTooltip(component));
            if (component.sugar != 0) overview.add(getSugarTooltip(component));
            tooltip.add(ScreenTexts.space());
            tooltip.addAll(overview);
        }
    }

    public static Text getWaterTooltip(NutritionComponent foodNutritions) {
        return ScreenTexts.space().append(Text.translatable("sandek.nutrition.water", foodNutritions.water).withColor(0x7C6D5F));
    }

    public static Text getVitaminTooltip(NutritionComponent foodNutritions) {
        return ScreenTexts.space().append(Text.translatable("sandek.nutrition.vitamin", foodNutritions.vitamin).withColor(0x7C6D5F));
    }

    public static Text getCelluloseTooltip(NutritionComponent foodNutritions) {
        return ScreenTexts.space().append(Text.translatable("sandek.nutrition.cellulose", foodNutritions.cellulose).withColor(0x7C6D5F));
    }

    public static Text getProteinTooltip(NutritionComponent foodNutrition) {
        return ScreenTexts.space().append(Text.translatable("sandek.nutrition.protein", foodNutrition.protein).withColor(0x7C6D5F));
    }

    public static Text getSugarTooltip(NutritionComponent foodNutrition) {
        return ScreenTexts.space().append(Text.translatable("sandek.nutrition.sugar", foodNutrition.sugar).withColor(0x7C6D5F));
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
