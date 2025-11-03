package net.sandek.entity;

import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.sandek.block.BlockMiningLevel;
import net.sandek.block.BlockHardness;
import net.sandek.main.init.SandekInteractionRangeManager;

public class EntityUtils {
    public static boolean canMobHarvest(HostileEntity hostileEntity, BlockState state) {
        return BlockMiningLevel.canMine(hostileEntity.getMainHandStack(), state);
    }

    public static boolean canLivingSee(LivingEntity seeker, Vec3d target) {
        Vec3d vec3d = new Vec3d(seeker.getX(), seeker.getEyeY(), seeker.getZ());
        return target.distanceTo(vec3d) < 128.0 &&
                seeker.getWorld()
                        .raycast(new RaycastContext(vec3d, target, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, seeker))
                        .getType() == HitResult.Type.MISS;
    }

    public static boolean canLivingReachBlock(LivingEntity entity, BlockPos blockPos) {
        Box blockBox = Box.of(blockPos.toCenterPos(), 1, 1, 1);
        return getBlockReachBox(entity).intersects(blockBox);
    }

    public static Box getBlockReachBox(LivingEntity entity) {
        double base = 2.75;
        double extra = getExtraBlockReach(entity.getMainHandStack());
        return entity.getBoundingBox().expand(base + extra, extra, base + extra);
    }

    public static boolean canLivingReach(LivingEntity from, Entity to) {
        if (to.getWorld() != from.getWorld()) {
            return false;
        } else {
            Vec3d vec3d = new Vec3d(from.getX(), from.getBlockY(), from.getZ());
            Vec3d vec3d2 = new Vec3d(from.getX(), from.getBlockY() + 1, from.getZ());
            Vec3d vec3d3 = new Vec3d(to.getX(), to.getEyeY(), to.getZ());
            boolean b1 = vec3d3.distanceTo(vec3d2) < 128.0 &&
                    from.getWorld()
                            .raycast(new RaycastContext(vec3d2, vec3d3, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, from))
                            .getType() == HitResult.Type.MISS;
            boolean b2 = vec3d3.distanceTo(vec3d) < 128.0 &&
                    from.getWorld()
                            .raycast(new RaycastContext(vec3d, vec3d3, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, from))
                            .getType() == HitResult.Type.MISS;
            return b1 || b2;
        }
    }

    public static int getBlockBreakingTicks(HostileEntity hostile, BlockPos blockPos) {
        BlockState state = hostile.getWorld().getBlockState(blockPos);
        Difficulty difficulty = hostile.getWorld().getDifficulty();
        float multiplier = difficulty.getId() / 3f;
        if (state.isAir()) return 0;
        int h = (int) (BlockHardness.get(state.getBlock(), hostile.getWorld()) * 100);
        float f = getBlockBreakingSpeed(hostile, state);
        return (int) (20 * (h / f) / multiplier);
    }

    public static float getBlockBreakingSpeed(HostileEntity hostile, BlockState blockState) {
        ItemStack stack = hostile.getMainHandStack();
        ItemEnchantmentsComponent component = stack.get(DataComponentTypes.ENCHANTMENTS);
        float f = stack.getMiningSpeedMultiplier(blockState);
        if (f > 1.0F && component != null) {
            // TODO i tried my best to deal with these fucking enchantment components
        }

        if (StatusEffectUtil.hasHaste(hostile)) {
            f *= 1.0F + (StatusEffectUtil.getHasteAmplifier(hostile) + 1) * 0.2F;
        }

        if (hostile.hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
            f *= switch (hostile.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) {
                case 0 -> 0.3F;
                case 1 -> 0.09F;
                case 2 -> 0.0027F;
                default -> 8.1E-4F;
            };
        }

        if (!hostile.isOnGround()) {
            f /= 5.0F;
        }

        return f;
    }

    public static double getExtraEntityReach(ItemStack stack) {
        return SandekInteractionRangeManager.ENTITY_INTERACTION_RANGE.getOrDefault(stack.getItem(), 0.0f);
    }

    public static double getExtraBlockReach(ItemStack stack) {
        return SandekInteractionRangeManager.BLOCK_INTERACTION_RANGE.getOrDefault(stack.getItem(), 0.0f);
    }
}
