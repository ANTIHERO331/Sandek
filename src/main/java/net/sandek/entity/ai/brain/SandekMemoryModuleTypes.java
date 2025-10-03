package net.sandek.entity.ai.brain;

import com.mojang.serialization.Codec;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.GlobalPos;
import net.sandek.main.Sandek;

import java.util.List;
import java.util.Optional;

public class SandekMemoryModuleTypes {
    public static final MemoryModuleType<List<ZombieEntity>> NEARBY_ZOMBIES = register("nearby_zombies");
    public static final MemoryModuleType<GlobalPos> CURRENT_MINING_TARGET = register("current_mining_target");
    public static final MemoryModuleType<List<GlobalPos>> MINING_TARGETS = register("mining_targets");

    public static void init() {}

    private static <U> MemoryModuleType<U> register(String id, Codec<U> codec) {
        return Registry.register(Registries.MEMORY_MODULE_TYPE, Identifier.of(Sandek.ID, id), new MemoryModuleType<>(Optional.of(codec)));
    }

    private static <U> MemoryModuleType<U> register(String id) {
        return Registry.register(Registries.MEMORY_MODULE_TYPE, Identifier.of(Sandek.ID, id), new MemoryModuleType<>(Optional.empty()));
    }
}
