package net.sandek.main.registry;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;
import net.sandek.main.Sandek;
import net.sandek.world.gen.SandekGeneratorConditions;

import java.util.Map;
import java.util.function.BooleanSupplier;

public class SandekRegistries {
    public static final Map<Item, Double> ITEM_DIFFICULTY = Maps.newHashMap();
    public static final Map<Item, Double> ITEM_PUNISH_DIFFICULTY = Maps.newHashMap();
    public static final Map<Identifier, Integer> CRAFTING_RECIPE_LEVEL = Maps.newHashMap();
    public static final Map<Item, Integer> STACK_LIMIT = Maps.newHashMap();
    public static final Map<ToolMaterial, Integer> MATERIAL_DURABILITIY = Maps.newHashMap();
    public static final Map<ToolMaterial, Integer> MATERIAL_LEVEL = Maps.newHashMap();
    public static final Map<Block, Integer> REQUIRED_LEVEL = Maps.newHashMap();
    public static final Map<Block, Float> REMAPPED_BLOCK_HARDNESS = Maps.newHashMap();
    public static final Map<Item, Integer> GEM_XP_REWARD = Maps.newHashMap();
    public static final Map<Identifier, Integer> COOKING_RECIPE_LEVEL = Maps.newHashMap();
    public static final Map<Item, Integer> HEAT_LEVEL = Maps.newHashMap();
    public static final SandekRegistry.SandekSimpleSingleRegistry<Block> DROPPABLE_REPLACEABLE_BLOCK = SandekRegistry.ofIndexed("droppable_replaceable_block");
    public static final SandekRegistry<RegistryKey<Structure>, SandekGeneratorConditions.Condition> GENERATION_CODITION = SandekRegistry.of("generation_condition");
    public static final Map<Item, Integer> BAVINS = Maps.newLinkedHashMap();

    public static <K, V> void register(SandekRegistry<K, V> featureEntry, K key, V value) {
        featureEntry.register(key, value);
    }

    /**
     * The method defaults to override existing entries.
     */
    public static <K, V> void register(Map<K, V> featureEntry, K key, V value) {
        register(featureEntry, key, value, () -> {
            if (featureEntry.containsKey(key)) tryReplace(featureEntry, key, value);
            else featureEntry.put(key, value);
            return true;
        });
    }

    public static <K, V> void register(Map<K, V> featureEntry, K key, V value, BooleanSupplier overridePredicate) {
        if (overridePredicate.getAsBoolean()) return;

        if (featureEntry.containsKey(key)) {
            Sandek.LOGGER.warn("Duplicate registry entry {} in registry {}", key);
        } else featureEntry.put(key, value);
    }

    public static <K, V> void tryReplace(Map<K, V> featureEntry, K key, V value) {
        if (!featureEntry.containsKey(key)) {
            Sandek.LOGGER.debug("Entry {}: {} does not exist in {}, will add it by default", key, value, featureEntry);
            featureEntry.put(key, value);
            return;
        }
        featureEntry.replace(key, value);
    }

    public static <K, V> boolean isRegistryContains(Map<K, V> featureEntry, V value) {
        return featureEntry.containsValue(value);
    }

    public static <K, V> boolean isRegistryContainsKey(Map<K, V> featureEntry, K key) {
        return featureEntry.containsKey(key);
    }
}
