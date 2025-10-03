package net.sandek.entity.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class ResistanceStatusEffect extends StatusEffect {
    public static final Identifier RESISTANCE_MODIFIER_IDENTIFIER = Identifier.of(Sandek.ID, "armor.resistance_effect_bonus");

    public ResistanceStatusEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }
}
