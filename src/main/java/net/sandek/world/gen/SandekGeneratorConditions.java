package net.sandek.world.gen;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;
import net.minecraft.world.gen.structure.StructureKeys;
import net.sandek.main.registry.SandekRegistries;

public class SandekGeneratorConditions {
    public static boolean test(Condition condition, int dayTime) {
        return condition.test(dayTime);
    }

    private static void register(RegistryKey<Structure> structureKey, int dayTime) {
        register(structureKey, new Condition(dayTime));
    }

    private static void register(RegistryKey<Structure> structureKey, Condition condition) {
        SandekRegistries.GENERATION_CODITION.register(structureKey, condition);
    }

    public static void unload() {
        SandekRegistries.GENERATION_CODITION.clear();
    }

    public static void load() {
        register(StructureKeys.VILLAGE_PLAINS, 32);
        register(StructureKeys.VILLAGE_DESERT, 32);
        register(StructureKeys.VILLAGE_SAVANNA, 32);
        register(StructureKeys.VILLAGE_TAIGA, 32);
        register(StructureKeys.VILLAGE_SNOWY, 32);
        register(StructureKeys.RUINED_PORTAL_NETHER, 32);
    }

    public record Condition(int minDayTime) {
        public boolean test(int dayTime) {
            return dayTime >= minDayTime;
        }
    }
}
