package net.sandek.entity.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekStatusEffects {
    public static final RegistryEntry<StatusEffect> HYPERGLYCEMIA = register("hyperglycemia", new HyperGlycemiaStatusEffect(StatusEffectCategory.HARMFUL, 0xFFDE59));
    public static final RegistryEntry<StatusEffect> DEHYDRATION = register("dehydration", new DehydrationStatusEffect(StatusEffectCategory.HARMFUL, 0x123350));

    public static void init() {}

    private static RegistryEntry<StatusEffect> register(String id, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Sandek.ID, id), statusEffect);
    }
}
