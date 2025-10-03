package net.sandek.main.registry;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekRegistryKeys {
    public static final RegistryKey<Registry<Double>> CRAFTING_DIFFICULTY = of("crafting_difficulty");
    public static final RegistryKey<Registry<Integer>> CRAFTING_RECIPE_LEVEL = of("crafting_recipe_level");
    public static final RegistryKey<Registry<Integer>> COOKING_RECIPE_LEVEL = of("cooking_recipe_level");
    public static final RegistryKey<Registry<Integer>> STACK_LIMIT = of("stack_limit");
    public static final RegistryKey<Registry<Integer>> MATERIAL_DURABILITY = of("material_durability");
    public static final RegistryKey<Registry<Integer>> MATERIAL_LEVEL = of("material_level");
    public static final RegistryKey<Registry<Integer>> BLOCK_HARVEST_LEVEL = of("block_harvest_level");
    public static final RegistryKey<Registry<Float>> REMAPPED_BLOCK_HARDNESS = of("remapped_block_hardness");

    private static <T> RegistryKey<Registry<T>> of(String id) {
        return RegistryKey.ofRegistry(Identifier.of(Sandek.ID, id));
    }
}
