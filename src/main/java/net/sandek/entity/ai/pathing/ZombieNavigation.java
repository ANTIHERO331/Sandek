package net.sandek.entity.ai.pathing;

import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.PathNode;
import net.minecraft.entity.ai.pathing.PathNodeNavigator;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class ZombieNavigation extends MobNavigation {
    public ZombieNavigation(ZombieEntity zombieEntity, World world) {
        super(zombieEntity, world);
    }

    @Override
    protected PathNodeNavigator createPathNodeNavigator(int range) {
        this.nodeMaker = new ZombiePathNodeMaker();
        nodeMaker.setCanEnterOpenDoors(true);
        return new PathNodeNavigator(nodeMaker, range);
    }

    // TODO design zombie block breaking
    class ZombiePathNodeMaker extends LandPathNodeMaker {
        @Override
        protected boolean isValidAdjacentSuccessor(@Nullable PathNode currentNode, PathNode successor) {
//            if (currentNode == null || currentNode.visited) return false;
//            BlockState blockState = ZombieNavigation.this.entity.getWorld().getBlockState(new BlockPos(currentNode.x, currentNode.y, currentNode.z));
//            if ()
//
//            float hardness = RemappedHardnesses.get(blockState.getBlock(), ZombieNavigation.this.entity.getWorld()) * 100;
//
//
            return super.isValidAdjacentSuccessor(currentNode, successor);
        }
    }
}
