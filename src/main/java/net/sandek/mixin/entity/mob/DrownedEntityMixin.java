package net.sandek.mixin.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.world.World;
import net.sandek.entity.ai.goal.ConsumeItemGoal;
import net.sandek.entity.ai.goal.FindAndPickItemGoal;
import net.sandek.entity.ai.goal.ZombieActiveTargetGoal;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DrownedEntity.class)
public abstract class DrownedEntityMixin extends ZombieEntity {
    @Shadow public abstract boolean canDrownedAttackTarget(@Nullable LivingEntity target);

    public DrownedEntityMixin(EntityType<? extends ZombieEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "initCustomGoals", at = @At("TAIL"))
    private void sandek$initCustom(CallbackInfo ci) {
        this.targetSelector.clear(goal -> goal instanceof ActiveTargetGoal<?>);

        this.goalSelector.add(2, new FindAndPickItemGoal(this));
        this.goalSelector.add(3, new ConsumeItemGoal(this, stack -> stack.isIn(ItemTags.FISHES) && !stack.isOf(Items.PUFFERFISH)));
        this.targetSelector.add(2, new ZombieActiveTargetGoal<>(this, PlayerEntity.class, 5, true, false, this::canDrownedAttackTarget).setMaxTimeWithoutVisibility(6000));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, MerchantEntity.class, false).setMaxTimeWithoutVisibility(1000));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, IronGolemEntity.class, true).setMaxTimeWithoutVisibility(600));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, AxolotlEntity.class, 1, true, false, this::canDrownedAttackTarget).setMaxTimeWithoutVisibility(600));
        this.targetSelector.add(5, new ZombieActiveTargetGoal<>(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
    }

    @Inject(method = "createDrownedAttributes", at = @At("HEAD"), cancellable = true)
    private static void sandek$createDrownedAttributes(CallbackInfoReturnable<DefaultAttributeContainer.Builder> cir) {
        cir.setReturnValue(ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32)
                .add(EntityAttributes.GENERIC_STEP_HEIGHT, 1.0)
        );
    }
}
