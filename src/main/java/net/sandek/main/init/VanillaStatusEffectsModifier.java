package net.sandek.main.init;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.sandek.entity.effect.ResistanceStatusEffect;

public class VanillaStatusEffectsModifier {
    private static void register(RegistryEntry<StatusEffect> oldValue, StatusEffect newValue) {
        Identifier id = Registries.STATUS_EFFECT.getId(oldValue.value());
        Registry.registerReference(Registries.STATUS_EFFECT, id, newValue);
    }

    public static void bootstrap() {}

    static {
        register(StatusEffects.RESISTANCE,
                new ResistanceStatusEffect(StatusEffectCategory.BENEFICIAL, 9520880).addAttributeModifier(
                        EntityAttributes.GENERIC_ARMOR,
                        ResistanceStatusEffect.RESISTANCE_MODIFIER_IDENTIFIER,
                        1,
                        EntityAttributeModifier.Operation.ADD_VALUE
                ));
    }
}
