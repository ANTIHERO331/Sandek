package net.sandek.entity.ai.goal;

import com.google.common.collect.Lists;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;
import net.sandek.block.RemappedHardnesses;
import net.sandek.main.init.SandekInteractionRangeManager;

import java.util.*;

/**
 * Notice: the codes below is from mod EnhancedAI on the GitHub website:
 * <p>
 *
 * <a href="https://github.com/Insane96/EnhancedAI">EnhancedAI GitHub</a>
 */

// TODO deprecate this, because it causes severe low tps.
@Deprecated
public class BreakBlockGoal extends Goal {
    private final MobEntity mob;
    private LivingEntity target;
    private final List<BlockPos> targetBlockPositions = Lists.newArrayList();
    private int currentBreakProgress = -1;
    private BlockState blockState = null;
    private int prevBreakProgress = -1;
    private Vec3d lastPosition = null;
    private int lastPositionTicks = 0;
    private Path path = null;

    public BreakBlockGoal(MobEntity mob) {
        this.mob = mob;
        this.setControls(EnumSet.of(Control.LOOK, Control.MOVE));
    }

    @Override
    public boolean canStart() {
        if (this.mob.getWorld().getDifficulty() != Difficulty.HARD) return false;

        if (this.mob.getTarget() == null) return false;

        return this.isStuck()
                && !this.mob.isInAttackRange(mob.getTarget())
                && this.mob.squaredDistanceTo(mob.getTarget()) < 256;
    }

    @Override
    public boolean shouldContinue() {
        if (this.blockState != null && !this.canHarvest(this.blockState, this.mob.getMainHandStack())) {
            this.mob.getWorld().setBlockBreakingInfo(this.mob.getId(), targetBlockPositions.getFirst(), -1);
            return false;
        }

        if (this.target == null || !this.target.isAlive()) return false;

        if (this.mob.isDead()) return false;

        return !this.targetBlockPositions.isEmpty()
                && !this.mob.isInAttackRange(target)
                && !mob.canSee(target)
                && this.targetBlockPositions.getFirst().getSquaredDistance(this.mob.getBlockPos()) < getBlockInteractionRange() * getBlockInteractionRange()
                && this.mob.getNavigation().isIdle()
                && !this.mob.getWorld().getBlockState(this.targetBlockPositions.getFirst()).isAir()
                && this.path != null && this.path.getManhattanDistanceFromTarget() > 1.5d;
    }

    @Override
    public void start() {
        this.target = this.mob.getTarget();
        if (this.target == null) return;
        findTargetBlockPositions();
        if (!this.targetBlockPositions.isEmpty()) {
            initBlockBreak();
        }
    }

    @Override
    public void stop() {
        this.target = null;
        if (!this.targetBlockPositions.isEmpty()) {
            this.mob.getWorld().setBlockBreakingInfo(this.mob.getId(), targetBlockPositions.getFirst(), -1);
            this.targetBlockPositions.clear();
        }
        this.currentBreakProgress = -1;
        this.prevBreakProgress = -1;
        this.blockState = null;
        this.lastPosition = null;
        this.path = null;
    }

    @Override
    public void tick() {
        if (this.targetBlockPositions.isEmpty()) return;
        if (this.blockState != null && !this.canHarvest(this.blockState, this.mob.getMainHandStack())) return;
        World world = mob.getWorld();

        currentBreakProgress++;
        mob.getLookControl().lookAt(targetBlockPositions.getFirst().toCenterPos());
        int adjustedProgress;
        int progress = MathHelper.floor((float) this.currentBreakProgress / getMaxBreakProgress() * 10.0f);
        if ((adjustedProgress = progress - 1) != prevBreakProgress) {
            mob.getLookControl().lookAt(targetBlockPositions.getFirst().toCenterPos());
            mob.getNavigation().stop();
            mob.swingHand(this.mob.getActiveHand());
            world.setBlockBreakingInfo(this.mob.getId(), this.targetBlockPositions.getFirst(), adjustedProgress);
            world.syncWorldEvent(WorldEvents.BLOCK_BROKEN, this.targetBlockPositions.getFirst(), Block.getRawIdFromState(this.mob.getWorld().getBlockState(this.targetBlockPositions.getFirst())));
            prevBreakProgress = adjustedProgress;
        }

        if (this.currentBreakProgress >= getMaxBreakProgress()) {
            world.breakBlock(this.targetBlockPositions.getFirst(), true, this.mob);
            world.setBlockBreakingInfo(this.mob.getId(), targetBlockPositions.getFirst(), -1);

            ItemStack stack = this.mob.getMainHandStack();
            if (!stack.isEmpty() && stack.getItem() instanceof ToolItem) {
                stack.getItem().postMine(stack, world, blockState, targetBlockPositions.getFirst(), this.mob);
            }
            if (!this.targetBlockPositions.isEmpty()) {
                this.targetBlockPositions.removeFirst();
            }

            if (!this.targetBlockPositions.isEmpty()) {
                initBlockBreak();
            } else if (this.mob.squaredDistanceTo(this.target) > getEntityInteractionRange() * getEntityInteractionRange()
                    && !this.mob.getVisibilityCache().canSee(this.target)) {
                start();
            }
        }
    }

    private void initBlockBreak() {
        this.blockState = this.mob.getWorld().getBlockState(this.targetBlockPositions.getFirst());
        this.currentBreakProgress = 0;
        this.path = this.mob.getNavigation().findPathTo(this.target, 1);
    }

    private void findTargetBlockPositions() {
        int mobHeight = MathHelper.ceil(this.mob.getHeight());
        for (int i = 0; i < mobHeight; i++) {
            BlockHitResult blockHitResult = this.mob.getWorld().raycast(new RaycastContext(this.mob.getPos().add(0, i + 0.5d, 0), this.target.getEyePos().add(0, i, 0), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this.mob));
            if (blockHitResult.getType() == HitResult.Type.MISS) continue;
            if (this.targetBlockPositions.contains(blockHitResult.getBlockPos())) continue;
            double squaredDistance = this.mob.squaredDistanceTo(blockHitResult.getPos());
            if (squaredDistance > getBlockInteractionRange() * getBlockInteractionRange()) continue;

            BlockState state = this.mob.getWorld().getBlockState(blockHitResult.getBlockPos());
            if (state.hasBlockEntity() || RemappedHardnesses.get(state, this.mob.getWorld(), blockHitResult.getBlockPos()) == -1) continue;
            if (state.hasBlockEntity()) continue;

            this.targetBlockPositions.add(blockHitResult.getBlockPos());
        }
        Collections.reverse(this.targetBlockPositions);
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    public boolean isStuck() {
        if (this.mob.getTarget() == null) return false;
        if (this.lastPosition == null || this.mob.squaredDistanceTo(this.lastPosition) > 2.25d) {
            this.lastPosition = this.mob.getPos();
            this.lastPositionTicks = this.mob.age;
        }
        return this.mob.getNavigation().isIdle() || this.mob.age - this.lastPositionTicks >= 60;
    }

    private int getMaxBreakProgress() {
        BlockState state = this.mob.getWorld().getBlockState(this.targetBlockPositions.getFirst());
        float miningSpeedMultiplier = this.getBlockBreakingSpeed();
        float returnValue = 50 * (RemappedHardnesses.get(state, mob.getWorld(), this.targetBlockPositions.getFirst()) * 100f / miningSpeedMultiplier);
        return (int) returnValue;
    }

    private double getBlockInteractionRange() {
        ItemStack stack = mob.getMainHandStack();
        return 2.5 + SandekInteractionRangeManager.BLOCK_INTERACTION_RANGE.getOrDefault(stack.getItem(), 0f);
    }

    private double getEntityInteractionRange() {
        ItemStack stack = mob.getMainHandStack();
        return 1.5 + SandekInteractionRangeManager.ENTITY_INTERACTION_RANGE.getOrDefault(stack.getItem(), 0f);
    }

    private float getBlockBreakingSpeed() {
        ItemStack stack = mob.getMainHandStack();
        Optional<RegistryWrapper.Impl<Enchantment>> optional = mob.getWorld().getRegistryManager().getOptionalWrapper(RegistryKeys.ENCHANTMENT);
        float miningSpeed = stack.getMiningSpeedMultiplier(this.blockState) / 2;
        if (optional.isEmpty()) return miningSpeed;
        RegistryWrapper.Impl<Enchantment> wrapper = optional.get();

        if (miningSpeed > 1) {
            var optional2 = wrapper.getOptional(Enchantments.EFFICIENCY);
            int efficiencyLevel = optional2.map(enchantmentReference -> EnchantmentHelper.getLevel(enchantmentReference, stack)).orElse(0);
            if (efficiencyLevel > 0 && !stack.isEmpty()) {
                miningSpeed += (float) (efficiencyLevel * efficiencyLevel + 1);
            }
        }
        if (StatusEffectUtil.hasHaste(mob)) {
            miningSpeed *= 1.0F + (StatusEffectUtil.getHasteAmplifier(mob) + 1) * 0.2F;
        }
        if (mob.hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
            miningSpeed *= switch (Objects.requireNonNull(mob.getStatusEffect(StatusEffects.MINING_FATIGUE)).getAmplifier()) {
                case 0 -> 0.3F;
                case 1 -> 0.09F;
                case 2 -> 0.0027F;
                default -> 8.1E-4F;
            };
        }

        var optional3 = wrapper.getOptional(Enchantments.AQUA_AFFINITY);
        int aquaAffinityLevel = optional3.map(enchantmentReference -> EnchantmentHelper.getLevel(enchantmentReference, stack)).orElse(0);
        if (this.mob.isSubmergedIn(FluidTags.WATER) && aquaAffinityLevel == 0) {
            miningSpeed /= 5.0F;
        }
        return miningSpeed;
    }

    private boolean canHarvest(BlockState state, ItemStack stack) {
        return !state.isToolRequired() || stack.isSuitableFor(this.blockState);
    }
}
