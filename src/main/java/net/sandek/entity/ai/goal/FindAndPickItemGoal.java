package net.sandek.entity.ai.goal;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

import java.util.EnumSet;
import java.util.List;

public class FindAndPickItemGoal extends Goal {
    protected final MobEntity mob;
    protected ItemEntity itemTarget;
    private Path path = null;

    public FindAndPickItemGoal(MobEntity mob) {
        this.mob = mob;
        this.setControls(EnumSet.of(Control.LOOK, Control.MOVE));
    }

    @Override
    public boolean canStart() {
        findNearestPreferItem();
        if (itemTarget != null && mobWillingToPickUp(itemTarget.getStack())) {
            if (itemTarget.getPos().equals(mob.getPos())) return true;
            path = mob.getNavigation().findPathTo(itemTarget, 0);
            return path != null && path.reachesTarget();
        }
        return false;
    }

    @Override
    public void start() {
        this.mob.getNavigation().startMovingAlong(path, 1.0);
    }

    @Override
    public void tick() {
        if (this.mob.getTarget() == null && itemTarget != null) {
            this.mob.getLookControl().lookAt(itemTarget);
        }
    }

    @Override
    public boolean shouldContinue() {
        return itemTarget != null && itemTarget.isAlive() && mob.getStackInHand(mob.getActiveHand()) != itemTarget.getStack();
    }

    @Override
    public void stop() {
        itemTarget = null;
    }

    public void findNearestPreferItem() {
        double cachedDistance = -1.0;
        for (ItemEntity itemEntity : getLookup()) {
            if (cachedDistance == -1.0 || itemEntity.squaredDistanceTo(mob) < cachedDistance) {
                cachedDistance = itemEntity.squaredDistanceTo(mob);
                itemTarget = itemEntity;
            }
        }
    }

    protected List<? extends ItemEntity> getLookup() {
        return mob.getWorld()
                .getEntitiesByClass(
                        ItemEntity.class,
                        mob.getBoundingBox().expand(5, 5, 5),
                        itemEntity ->
                                mob.canSee(itemEntity)
                                && mob.prefersNewEquipment(itemEntity.getStack(), mob.getStackInHand(mob.getActiveHand()))
                );
    }

    public boolean mobWillingToPickUp(ItemStack targetStack) {
        if (mob.getStackInHand(mob.getActiveHand()).isEmpty()) {
            if (mob.getHealth() < mob.getMaxHealth() && mob.getRandom().nextDouble() < (1 - mob.getHealth() / mob.getMaxHealth()) / 100)
                return targetStack.isIn(ItemTags.MEAT) && !targetStack.isOf(Items.ROTTEN_FLESH);
            return targetStack.isIn(ConventionalItemTags.MELEE_WEAPON_TOOLS) || targetStack.isIn(ConventionalItemTags.ARMORS);
        } else {
            return mob.prefersNewEquipment(targetStack, mob.getStackInHand(mob.getActiveHand()));
        }
    }

    public double getFollowRange() {
        return mob.getAttributeValue(EntityAttributes.GENERIC_FOLLOW_RANGE);
    }
}
