package net.sandek.entity.ai.goal;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.sandek.block.BlockHardness;
import net.sandek.entity.EntityUtils;
import net.sandek.entity.ai.ZombieEventHandler;
import net.sandek.entity.mob.EntityStuckable;

import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Notice: this code below is adapted from mod EnhancedAI.
 * <p>
 * According to game test, it will cause severe performance cost.
 * <p>
 * This code will be replaced by a more performanced one.
 * <p>
 * Code resource: <a href="https://github.com/Insane96/EnhancedAI">EnhancedAI GitHub</a>
 */

public class BreakBlockGoal extends Goal {
    private final HostileEntity mob;
    private final World world;
    private final List<BlockPos> blocksToMine = Lists.newArrayList();
    private LivingEntity target;
    private BlockPos posToMine = null;
    private BlockState stateToMine = null;
    private int breakingTicks = -1;
    private int prevBreakProgress = -1;
    private int totalBreakingTicks = -1;

    public BreakBlockGoal(HostileEntity mob) {
        this.mob = mob;
        this.world = mob.getWorld();
        this.setControls(EnumSet.of(Control.LOOK, Control.MOVE));
    }

    @Override
    public boolean canStart() {
        if (this.world.getDifficulty() != Difficulty.HARD) return false;

        if (this.mob.getTarget() == null) return false;

        return this.isStuck()
                && !this.mob.isInAttackRange(mob.getTarget())
                && this.mob.squaredDistanceTo(mob.getTarget()) < 256;
    }

    @Override
    public boolean shouldContinue() {
        if (world != mob.getWorld()) return false;
        if (posToMine == null) return false;
        if (!world.getBlockState(posToMine).isOf(stateToMine.getBlock())) {
            stateToMine = world.getBlockState(posToMine);
            return false;
        }

        if (stateToMine != null && !EntityUtils.canMobHarvest(mob, this.stateToMine)) {
            world.setBlockBreakingInfo(mob.getId(), posToMine, -1);
            return false;
        }

        if (this.target == null || !this.target.isAlive()) return false;

        if (mob.isDead()) return false;

        return !mob.isInAttackRange(target)
                && EntityUtils.canLivingReachBlock(mob, posToMine)
                && this.mob.getNavigation().isIdle()
                && !(stateToMine.isAir() || stateToMine.getCollisionShape(world, posToMine).isEmpty())
                && isStuck();
    }

    @Override
    public void start() {
        this.target = this.mob.getTarget();
        if (this.target == null) return;
        findTargetBlockPositions();
        if (!blocksToMine.isEmpty()) {
            initBlockBreak();
        }
    }

    @Override
    public void stop() {
        this.target = null;
        if (!this.blocksToMine.isEmpty()) {
            this.world.setBlockBreakingInfo(this.mob.getId(), posToMine, -1);
            this.blocksToMine.clear();
        }
        this.breakingTicks = -1;
        this.prevBreakProgress = -1;
        this.stateToMine = null;
        this.totalBreakingTicks = -1;
        this.posToMine = null;
    }

    @Override
    public void tick() {
        if (posToMine == null) return;
        if (stateToMine != null && !EntityUtils.canMobHarvest(mob, stateToMine)) return;

        if (totalBreakingTicks == -1 && stateToMine != null)
            totalBreakingTicks = EntityUtils.getBlockBreakingTicks(mob, posToMine);

        breakingTicks++;
        mob.getLookControl().lookAt(posToMine.toCenterPos());
        int adjustedProgress;
        int progress = MathHelper.floor((float) this.breakingTicks / totalBreakingTicks * 10);
        if ((adjustedProgress = progress - 1) != prevBreakProgress) {
            mob.getLookControl().lookAt(posToMine.toCenterPos());
            mob.getNavigation().stop();
            mob.swingHand(this.mob.getActiveHand());
            world.setBlockBreakingInfo(this.mob.getId(), posToMine, adjustedProgress);
            world.syncWorldEvent(WorldEvents.BLOCK_BROKEN, posToMine, Block.getRawIdFromState(this.world.getBlockState(posToMine)));
            onBreak();
            prevBreakProgress = adjustedProgress;
        }

        if (breakingTicks >= totalBreakingTicks) {
            world.breakBlock(posToMine, true, this.mob);
            world.setBlockBreakingInfo(this.mob.getId(), posToMine, -1);

            ItemStack stack = mob.getMainHandStack();
            stack.getItem().postMine(stack, world, stateToMine, posToMine, this.mob);
            if (!blocksToMine.isEmpty()) this.blocksToMine.removeFirst();

            if (!blocksToMine.isEmpty()) initBlockBreak();
            else if (!mob.isInAttackRange(target) && !this.mob.getVisibilityCache().canSee(this.target)) start();
        }
    }

    private void onBreak() {
        if (!world.isClient) {
            CompletableFuture.runAsync(() -> ZombieEventHandler.onMobBreakBlock((ServerWorld) world, posToMine, 4));
        }
    }

    private void initBlockBreak() {
        posToMine = this.blocksToMine.getFirst();
        stateToMine = this.world.getBlockState(posToMine);
        breakingTicks = 0;
    }

    private void findTargetBlockPositions() {
        world.getProfiler().push("findingBlocks");
        int mobHeight = MathHelper.ceil(this.mob.getHeight());
        double d = 2.75 + EntityUtils.getExtraBlockReach(mob.getMainHandStack()) - 0.3;
        Box blockReachBox = mob.getBoundingBox().expand(d, EntityUtils.getExtraBlockReach(mob.getMainHandStack()), d);

        for (int i = 0; i < mobHeight; i++) {
            BlockHitResult blockHitResult = this.world.raycast(new RaycastContext(this.mob.getPos().add(0, i + 0.5d, 0), this.target.getEyePos().add(0, i, 0), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this.mob));

            BlockPos blockPos = blockHitResult.getBlockPos();
            if (blockHitResult.getType() == HitResult.Type.MISS) continue;
            if (blocksToMine.contains(blockPos)) continue;
            if (!blockReachBox.contains(blockPos.toCenterPos())) continue;

            BlockState state = this.world.getBlockState(blockHitResult.getBlockPos());
            if (BlockHardness.get(state, this.world, blockHitResult.getBlockPos()) == -1) continue;
            if (state.hasBlockEntity()) continue;

            blocksToMine.add(blockHitResult.getBlockPos());
        }
        Collections.reverse(this.blocksToMine);

        world.getProfiler().pop();
    }

    private void findTargetBlockPositions2() {
        world.getProfiler().push("findingBlocks");

        Path path = mob.getNavigation().findPathTo(target, 0);
        if (path != null) return;
        else {
            Object2IntMap<Direction> map = new Object2IntArrayMap<>();
            BlockPos mobBlockPos = mob.getBlockPos();
            for (Direction direction : Direction.values()) {
                if (direction.getAxis().isVertical()) continue;
                BlockPos side = mobBlockPos.offset(direction);
                BlockPos sideUp = side.up();
                BlockPos sideDown = side.down();

                int totalTickCost = 0;
                totalTickCost += EntityUtils.getBlockBreakingTicks(mob, sideUp);
                totalTickCost += EntityUtils.getBlockBreakingTicks(mob, side);
                totalTickCost += EntityUtils.getBlockBreakingTicks(mob, sideDown);
                map.put(direction, totalTickCost);
            }

            if (!map.isEmpty()) {
                Direction minTickDirection = Direction.EAST;
                int directionTick = -1;
                for (Object2IntMap.Entry<Direction> entry : map.object2IntEntrySet()) {
                    int i = entry.getIntValue();
                    if (directionTick == -1 || directionTick < i) {
                        directionTick = i;
                        minTickDirection = entry.getKey();
                    }
                }

                BlockPos side = mobBlockPos.offset(minTickDirection);
                blocksToMine.add(side);
                blocksToMine.add(side.up());
                blocksToMine.add(side.down());
                blocksToMine.sort(Comparator.comparingInt(e -> EntityUtils.getBlockBreakingTicks(mob, e)));
            }
        }

        world.getProfiler().pop();
    }

    private boolean canWalkThrough(BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.isAir() || state.getCollisionShape(world, pos).isEmpty();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return totalBreakingTicks != -1;
    }

    public boolean isStuck() {
        EntityStuckable stuckable = (EntityStuckable) mob;
        return this.mob.getNavigation().isIdle() || stuckable.isStuck();
    }
}
