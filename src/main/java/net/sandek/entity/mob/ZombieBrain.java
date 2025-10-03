package net.sandek.entity.mob;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.ForgetAngryAtTargetTask;
import net.minecraft.entity.ai.brain.task.LookAroundTask;
import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
import net.minecraft.entity.mob.ZombieEntity;
import net.sandek.entity.ai.brain.SandekMemoryModuleTypes;

public class ZombieBrain {
    public static final ImmutableList<SensorType<? extends Sensor<? super ZombieEntity>>> SENSOR_TYPES = ImmutableList.of(
            SensorType.NEAREST_PLAYERS,
            SensorType.NEAREST_LIVING_ENTITIES,
            SensorType.NEAREST_ITEMS,
            SensorType.HURT_BY
    );
    public static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES = ImmutableList.of(
            MemoryModuleType.NEAREST_VISIBLE_NEMESIS,
            MemoryModuleType.NEAREST_PLAYERS,
            MemoryModuleType.NEAREST_VISIBLE_PLAYER,
            MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER,
            MemoryModuleType.HURT_BY,
            MemoryModuleType.HURT_BY_ENTITY,
            MemoryModuleType.LOOK_TARGET,
            MemoryModuleType.WALK_TARGET,
            MemoryModuleType.NEAREST_ATTACKABLE,
            MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE,
            MemoryModuleType.ANGRY_AT,
            MemoryModuleType.MOBS,
            MemoryModuleType.VISIBLE_MOBS,
            MemoryModuleType.ATTACK_TARGET,
            MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS,
            SandekMemoryModuleTypes.NEARBY_ZOMBIES,
            SandekMemoryModuleTypes.CURRENT_MINING_TARGET,
            SandekMemoryModuleTypes.MINING_TARGETS
    );

    public static Brain<ZombieEntity> create(ZombieEntity zombieEntity, Brain<ZombieEntity> brain) {

        brain.setCoreActivities(ImmutableSet.of(Activity.CORE));
        brain.setDefaultActivity(Activity.IDLE);
        brain.resetPossibleActivities();
        return brain;
    }

    private static void addCoreActivity(Brain<ZombieEntity> zombieBrain) {
        zombieBrain.setTaskList(Activity.CORE, 0, ImmutableList.of(
                new LookAroundTask(45, 90),
                new MoveToTargetTask(),
                ForgetAngryAtTargetTask.create()
        ));
    }
}
