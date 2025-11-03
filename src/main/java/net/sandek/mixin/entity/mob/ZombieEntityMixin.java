package net.sandek.mixin.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ToolItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.sandek.entity.EntityUtils;
import net.sandek.entity.ai.goal.*;
import net.sandek.item.SandekItems;
import net.sandek.item.armor.ExtraArmorMaterials;
import net.sandek.item.tool.ExtraToolMaterials;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Objects;

@Mixin(ZombieEntity.class)
public abstract class ZombieEntityMixin extends HostileEntity {

    @Shadow
    public abstract void setBaby(boolean baby);
    @Shadow
    public abstract void setCanBreakDoors(boolean canBreakDoors);

    @Unique
    private final List<ZombieEntity> sandek$toNotifyEntities = Lists.newArrayList();
    @Unique
    private int sandek$senseCooldownTicker = 0;
    @Unique
    private int sandek$targetNotifierIterator = 0;
    @Unique
    private BreakBlockGoal sandek$breakBlockGoal;
    @Unique
    private boolean sandek$breakBlockEnabled = false;

    protected ZombieEntityMixin(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "<init>(Lnet/minecraft/entity/EntityType;Lnet/minecraft/world/World;)V", at = @At("TAIL"))
    private void sandek$init(EntityType<? extends MobEntity> entityType, World world, CallbackInfo ci) {
        sandek$breakBlockGoal = new BreakBlockGoal(this);
    }

    @Inject(method = "createZombieAttributes", at = @At("HEAD"), cancellable = true)
    private static void sandek$createZombieAttributes(CallbackInfoReturnable<DefaultAttributeContainer.Builder> cir) {
        cir.setReturnValue(HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64.0f)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.23f)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3.5f)
                .add(EntityAttributes.GENERIC_ARMOR, 4.0)
                .add(EntityAttributes.ZOMBIE_SPAWN_REINFORCEMENTS));
    }

    @Redirect(method = "initCustomGoals", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/ai/goal/RevengeGoal;setGroupRevenge([Ljava/lang/Class;)Lnet/minecraft/entity/ai/goal/RevengeGoal;"))
    private RevengeGoal sandek$setForZombies(RevengeGoal instance, Class<?>... noHelpTypes) {
        return instance.setGroupRevenge(noHelpTypes).setGroupRevenge(ZombieEntity.class);
    }

    @Inject(method = "initCustomGoals", at = @At("TAIL"))
    private void sandek$initCustomGoals(CallbackInfo ci) {
        this.targetSelector.clear(goal -> goal instanceof ActiveTargetGoal<?>);

        this.goalSelector.add(2, new FindAndPickItemGoal(this));
        this.goalSelector.add(3, new ConsumeItemGoal(this, stack -> stack.isIn(ItemTags.MEAT) && !stack.isOf(Items.ROTTEN_FLESH)));
        this.targetSelector.add(2, new ZombieActiveTargetGoal<>(this, PlayerEntity.class, true).setMaxTimeWithoutVisibility(6000));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, CowEntity.class, 1, true, false, livingEntity -> livingEntity.isAttackable() && livingEntity.isAlive()).setMaxTimeWithoutVisibility(600));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, SheepEntity.class, 1, true, false, livingEntity -> livingEntity.isAttackable() && livingEntity.isAlive()).setMaxTimeWithoutVisibility(600));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, PigEntity.class, 1, true, false, livingEntity -> livingEntity.isAttackable() && livingEntity.isAlive()).setMaxTimeWithoutVisibility(600));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, MerchantEntity.class, true).setMaxTimeWithoutVisibility(1000));
        this.targetSelector.add(3, new ZombieActiveTargetGoal<>(this, IronGolemEntity.class, true).setMaxTimeWithoutVisibility(1000));
        this.targetSelector.add(5, new ZombieActiveTargetGoal<>(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
    }

    @ModifyVariable(method = "setCanBreakDoors", at = @At("HEAD"), argsOnly = true)
    private boolean sandek$intercept(boolean value) {
        return false;
    }

    @Inject(method = "initialize", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/ZombieEntity;initEquipment(Lnet/minecraft/util/math/random/Random;Lnet/minecraft/world/LocalDifficulty;)V"))
    private void sandek$initExtra(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData, CallbackInfoReturnable<EntityData> cir) {
        if (getVehicle() == null || isBaby()) this.setBaby(false);
        this.setCanBreakDoors(false);
        this.setCanPickUpLoot(true);
        sandek$toNotifyEntities.clear();
    }

    @Redirect(method = "applyAttributeModifiers", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/mob/ZombieEntity;initAttributes()V"))
    private void sandek$invalidate(ZombieEntity instance) {
    }

    @Inject(method = "initEquipment", at = @At("HEAD"), cancellable = true)
    private void sandek$initCustomEquipment(Random random, LocalDifficulty localDifficulty, CallbackInfo ci) {
        if (random.nextFloat() < (this.getWorld().getDifficulty() == Difficulty.HARD ? 0.01F : 0.005F)) {
            int i = random.nextInt(8);
            switch (i) {
                case 0 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_SWORD));
                case 1 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_PICKAXE));
                case 2 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_SHOVEL));
                case 3 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_AXE));
                case 4 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_BATTLEAXE));
                case 5 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_DAGGER));
                case 6 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.RUSTED_IRON_HATCHET));
                case 7 -> equipStack(EquipmentSlot.MAINHAND, new ItemStack(SandekItems.IRON_SHEARS));
            }
        }
        ci.cancel();
    }

    @Override
    protected void mobTick() {
        sandek$senseCooldownTicker++;
        if (sandek$senseCooldownTicker > 100) {
            sandek$senseCooldownTicker = 0;
        }

        if (getTarget() != null) {
            if (sandek$toNotifyEntities.isEmpty() && sandek$targetNotifierIterator == 0) {
                sandek$toNotifyEntities.addAll(getWorld().getEntitiesByClass(ZombieEntity.class, this.getBoundingBox().expand(16, 8, 16),
                        zombieEntity -> !Objects.equals(zombieEntity, this)
                                && zombieEntity.getTarget() == null
                                && zombieEntity.canSee(getTarget())
                                && zombieEntity.distanceTo(getTarget()) < getAttributeValue(EntityAttributes.GENERIC_FOLLOW_RANGE)));
            }
            if (!sandek$toNotifyEntities.isEmpty() && sandek$targetNotifierIterator < sandek$toNotifyEntities.size()) {
                sandek$toNotifyEntities.get(sandek$targetNotifierIterator).setTarget(getTarget());
                sandek$targetNotifierIterator++;
            }

            if (sandek$targetNotifierIterator >= sandek$toNotifyEntities.size()) {
                sandek$toNotifyEntities.clear();
                sandek$targetNotifierIterator = 0;
            }
        } else {
            sandek$toNotifyEntities.clear();
        }

        if (getTarget() != null) {
            if (getTarget().distanceTo(this) < getAttributeValue(EntityAttributes.GENERIC_FOLLOW_RANGE) / 4
                    && getWorld().getDifficulty().getId() > 0
                    && getWorld().getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
                if (!sandek$breakBlockEnabled) {
                    this.goalSelector.add(2, sandek$breakBlockGoal);
                    sandek$breakBlockEnabled = true;
                }
            }
        } else if (sandek$breakBlockEnabled) {
            this.goalSelector.remove(sandek$breakBlockGoal);
            sandek$breakBlockEnabled = false;
        }
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        super.setTarget(target);
    }

    @Override
    public boolean cannotDespawn() {
        for (EquipmentSlot equipmentSlot : EquipmentSlot.values()) {
            if (hasStackEquipped(equipmentSlot)) return true;
        }
        return false;
    }

    @Override
    public Box getAttackBox() {
        Entity entity = this.getVehicle();
        Box box3;
        if (entity != null) {
            Box box = entity.getBoundingBox();
            Box box2 = this.getBoundingBox();
            box3 = new Box(
                    Math.min(box2.minX, box.minX), box2.minY, Math.min(box2.minZ, box.minZ), Math.max(box2.maxX, box.maxX), box2.maxY, Math.max(box2.maxZ, box.maxZ)
            );
        } else {
            box3 = this.getBoundingBox();
        }

        double d = 1.5 + EntityUtils.getExtraEntityReach(getMainHandStack()) - 0.3;
        return box3.expand(d, 0, d);
    }

    @Override
    public boolean prefersNewEquipment(ItemStack newStack, ItemStack oldStack) {
        if (newStack.isOf(Items.ROTTEN_FLESH)) {
            return false;
        }

        if (getHealth() < getMaxHealth()) {
            return newStack.isIn(ItemTags.MEAT);
        }

        if (newStack.getItem() instanceof ToolItem toolItem && toolItem.getMaterial() == ExtraToolMaterials.SILVER) {
            return false;
        }

        if (newStack.getItem() instanceof ArmorItem armorItem && armorItem.getMaterial() == ExtraArmorMaterials.SILVER) {
            return false;
        }

        return super.prefersNewEquipment(newStack, oldStack);
    }
}
