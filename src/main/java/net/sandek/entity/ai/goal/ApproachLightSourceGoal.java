package net.sandek.entity.ai.goal;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.LightType;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

public class ApproachLightSourceGoal extends Goal {
    private final MobEntity mob;
    private final double scanRange;
    private final List<BlockPos> lightPos = Lists.newArrayList();

    public ApproachLightSourceGoal(MobEntity mob, double scanRange) {
        this.mob = mob;
        this.scanRange = scanRange;
    }

    @Override
    public boolean canStart() {
        return mob.getTarget() == null && mob.getNavigation().isIdle();
    }

    @Override
    public void start() {
        if (lightPos.isEmpty()) {

        }
    }

    @Override
    public void tick() {
        if (!lightPos.isEmpty()) {

        }
    }
}
