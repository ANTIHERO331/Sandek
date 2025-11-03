package net.sandek.entity.ai;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

import java.util.List;

public class ZombieEventHandler {
    public static void onPlayerBlockBroken(ServerWorld world, BlockPos pos, double range) {
        Box box = Box.of(pos.toCenterPos(), range, range / 2, range);
        PlayerEntity player = world.getClosestPlayer(pos.getX(), pos.getY(), pos.getZ(), range / 2, true);
        List<ZombieEntity> entities = world.getNonSpectatingEntities(ZombieEntity.class, box);
        entities.stream().filter(zombieEntity -> zombieEntity.getTarget() == null || !zombieEntity.getTarget().isAlive()).forEach(zombieEntity -> {
            if (player != null && !player.isCreative()) {
                zombieEntity.setTarget(player);
            } else {
                zombieEntity.setPositionTarget(pos, 4);
            }
        });
    }

    public static void onMobBreakBlock(ServerWorld world, BlockPos breakingPos, double range) {
        Box box = Box.of(breakingPos.toCenterPos(), range, range / 2, range);
        List<PlayerEntity> entities = world.getNonSpectatingEntities(PlayerEntity.class, box);
        entities.stream().filter(LivingEntity::isSleeping).forEach(player -> {
            player.wakeUp();
            player.sendMessage(Text.translatable("bed.block_not_safe"), true);
        });
    }

    public static void onItemUsed(ServerWorld world, PlayerEntity user, double range) {
        if (user.isCreative()) return;
        Box box = user.getBoundingBox(user.getPose()).expand(range, range / 2, range);
        List<ZombieEntity> entities = world.getNonSpectatingEntities(ZombieEntity.class, box);
        entities.stream().filter(zombieEntity -> zombieEntity.getTarget() == null || !zombieEntity.getTarget().isAlive()).forEach(zombieEntity -> {
            zombieEntity.setTarget(user);
        });
    }

    public static void onBlockPlaced(ServerWorld world, PlayerEntity placer, double range) {
        if (placer.isCreative()) return;
        Box box = placer.getBoundingBox().expand(range, range, range);
        List<ZombieEntity> entities = world.getNonSpectatingEntities(ZombieEntity.class, box);
        entities.stream().filter(zombieEntity -> zombieEntity.getTarget() == null || !zombieEntity.getTarget().isAlive()).forEach(zombieEntity -> {
            zombieEntity.setTarget(placer);
        });
    }
}
