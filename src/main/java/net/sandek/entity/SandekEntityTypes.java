package net.sandek.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekEntityTypes {
    public static final EntityType<FallingAnvilEntity> FALLING_ANVIL = register("falling_anvil", EntityType.Builder.create(FallingAnvilEntity::new, SpawnGroup.MISC));

    private static <T extends Entity> EntityType<T> register(String id, EntityType.Builder<T> type) {
        return Registry.register(Registries.ENTITY_TYPE, Identifier.of(Sandek.ID, id), type.build(id));
    }

    public static void init() {}
}
