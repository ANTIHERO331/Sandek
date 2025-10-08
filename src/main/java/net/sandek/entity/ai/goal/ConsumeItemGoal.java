package net.sandek.entity.ai.goal;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.sandek.world.SandekGameRules;

import java.util.function.Predicate;

public class ConsumeItemGoal extends Goal {
    protected final MobEntity mob;
    private final Predicate<ItemStack> consumptionPredicate;
    private boolean using = false;
    private int usingTicks = 0;
    private int maxEatingCooldown;
    private int eatingCooldown;
    private ItemStack preferredHandStack = ItemStack.EMPTY;

    public ConsumeItemGoal(MobEntity mob, Predicate<ItemStack> consumptionPredicate) {
        this.mob = mob;
        this.consumptionPredicate = consumptionPredicate;
        this.maxEatingCooldown = mob.getWorld().getGameRules().getInt(SandekGameRules.CONSUMING_COOLDOWN);
    }

    @Override
    public void tick() {
        if (usingTicks > 0) usingTicks--;
        if (mob.age % 2 == 0) mob.spawnConsumptionEffects(preferredHandStack, 5);
        if (eatingCooldown > 0) {
            eatingCooldown--;
        }

        if (using && usingTicks == 0 && eatingCooldown == 0) {
            FoodComponent foodComponent = mob.getStackInHand(mob.getActiveHand()).get(DataComponentTypes.FOOD);

            if (foodComponent != null) {
                mob.spawnConsumptionEffects(preferredHandStack, 16);
                preferredHandStack.finishUsing(mob.getWorld(), mob);
                mob.heal(foodComponent.saturation());

                if (eatingCooldown == 0) {
                    preferredHandStack.decrement(1);
                    eatingCooldown = maxEatingCooldown;
                }
            }
        }
    }

    @Override
    public boolean shouldContinue() {
        return using && !preferredHandStack.isEmpty();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return usingTicks != 0 || eatingCooldown != 0;
    }

    @Override
    public boolean canStart() {
        if (eatingCooldown != 0) return false;

        preferredHandStack = mob.getStackInHand(mob.getActiveHand());
        return !preferredHandStack.isEmpty() && preferredHandStack.get(DataComponentTypes.FOOD) != null
                && consumptionPredicate.test(preferredHandStack)
                && mob.prefersNewEquipment(preferredHandStack, preferredHandStack)
                && mob.getHealth() < mob.getMaxHealth()
                && mob.getRandom().nextDouble() < (1 - mob.getHealth() / mob.getMaxHealth()) / 100;
    }

    @Override
    public void start() {
        super.start();
        mob.setCurrentHand(mob.getActiveHand());
        preferredHandStack = mob.getStackInHand(mob.getActiveHand());

        usingTicks = preferredHandStack.getMaxUseTime(mob);
        using = true;
    }

    @Override
    public boolean canStop() {
        return mob.age - mob.getLastAttackedTime() < 2;
    }

    @Override
    public void stop() {
        usingTicks = -1;
        using = false;
        preferredHandStack = ItemStack.EMPTY;
    }
}
