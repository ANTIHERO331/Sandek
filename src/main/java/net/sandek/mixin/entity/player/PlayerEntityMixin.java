package net.sandek.mixin.entity.player;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.sandek.api.HungerAccessor;
import net.sandek.api.ListIterator;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.api.TickedUsage;
import net.sandek.block.BlockHarvestLevels;
import net.sandek.crafting.CraftingHandler;
import net.sandek.entity.player.SandekNutritionManager;
import net.sandek.item.armor.ExtraArmorMaterials;
import net.sandek.item.tool.ExtraToolMaterials;
import net.sandek.main.init.SandekInteractionRangeManager;
import net.sandek.item.tool.BattleaxeItem;
import net.sandek.item.tool.DaggerItem;
import net.sandek.item.tool.HammerItem;
import net.sandek.main.Sandek;
import net.sandek.screen.CraftingDataDelegate;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Arrays;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity implements TickedUsage, PlayerDataAccessor {
    @Shadow @Final PlayerInventory inventory;
    @Shadow public int experienceLevel;
    @Shadow protected HungerManager hungerManager;

    @Shadow public abstract boolean damage(DamageSource source, float amount);

    @Shadow public abstract void addCritParticles(Entity target);

    @Shadow public abstract boolean isCreative();

    @Shadow public ScreenHandler currentScreenHandler;

    @Shadow public abstract void addExhaustion(float exhaustion);

    @Shadow public abstract HungerManager getHungerManager();

    @Shadow public abstract ItemStack getEquippedStack(EquipmentSlot slot);

    @Shadow @Final private PlayerAbilities abilities;
    @Unique
    private final SandekNutritionManager sandek$nutritionManager = new SandekNutritionManager();
    @Unique
    private final PropertyDelegate sandek$craftingData = new CraftingDataDelegate();
    @Unique
    private final CraftingHandler craftingHandler = new CraftingHandler((PlayerEntity) (Object) this, sandek$craftingData);
    @Unique
    private int sandek$lastUsedTicks;
    @Unique
    private int sandek$maxHealth = 6;
    @Unique
    private int sandek$iteratorTicks = 0;
    @Unique
    private final ListIterator<HostileEntity> sandek$hostileEntities$iterator = ListIterator.create(hostileEntity -> hostileEntity.setTarget(this));
    @Unique
    private final EquipmentSlot[] sandek$armorSlots = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/PlayerEntity;lastAttackedTicks:I", ordinal = 1))
    private void sandek$tickUsage(CallbackInfo ci) {
        sandek$lastUsedTicks++;
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/HungerManager;update(Lnet/minecraft/entity/player/PlayerEntity;)V"))
    private void sandek$tickNutritionManager(CallbackInfo ci) {
//        sandek$nutritionManager.update((PlayerEntity) (Object) this);

        var attribute = getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (attribute != null) {
            sandek$maxHealth = Math.min(20, 6 + 2 * Math.max(0, MathHelper.floor(experienceLevel / 5f)));
            attribute.setBaseValue(sandek$maxHealth);
            if (getHealth() > getMaxHealth()) setHealth(getHealth() - getMaxHealth());
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void sandek$tickMobNotifier(CallbackInfo ci) {
        if (!sandek$hostileEntities$iterator.isEmpty()) {
            sandek$hostileEntities$iterator.tick();

            if (sandek$hostileEntities$iterator.isFinished()) {
                sandek$hostileEntities$iterator.clear();
            }
        }
    }

    @Inject(method = "getNextLevelExperience", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$modifyNextLevelExperience(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue((this.experienceLevel + 2) * 10);
    }

    @ModifyReturnValue(method = "getBlockBreakingSpeed", at = @At("TAIL"))
    private float sandek$applyMiningBonus(float original) {
        return original * (1 + 0.02f * experienceLevel);
    }

    @ModifyReturnValue(method = "canHarvest", at = @At(value = "TAIL"))
    private boolean sandek$canHarvest(boolean original, @Local(argsOnly = true) BlockState state) {
        if (!getMainHandStack().isDamageable()) return BlockHarvestLevels.canBareMine(state.getBlock());
        return this.inventory.getMainHandStack().isSuitableFor(state);
    }

    @Inject(method = "attack", at = @At(value = "HEAD"))
    private void sandek$checkAttackDamage(Entity target, CallbackInfo ci) {
    }

    @ModifyVariable(method = "attack", at = @At(value = "STORE", ordinal = 0), name = "f")
    private float sandek$applyHungerPenalty(float value) {
        if (hungerManager.getFoodLevel() <= 0 && hungerManager.getSaturationLevel() <= 0)
            return (float) (value - getAttributeBaseValue(EntityAttributes.GENERIC_ATTACK_DAMAGE));
        return value;
    }

    @ModifyConstant(method = "attack", constant = @Constant(floatValue = 1.5f))
    private float sandek$applyToolCriticalBonus(float value) {
        Item mainHandWeapon = getMainHandStack().getItem();
        return switch (mainHandWeapon) {
            case BattleaxeItem battleaxeItem -> 2.3f;
            case AxeItem axeItem -> 1.8f;
            case HammerItem hammerItem -> 2.0f;
            default -> value;
        };
    }

    @Definition(id = "vec3d", local = @Local(type = Vec3d.class))
    @Definition(id = "target", local = @Local(type = Entity.class, argsOnly = true))
    @Definition(id = "getVelocity", method = "Lnet/minecraft/entity/Entity;getVelocity()Lnet/minecraft/util/math/Vec3d;")
    @Expression("vec3d = target.getVelocity()")
    @ModifyVariable(method = "attack", at = @At("MIXINEXTRAS:EXPRESSION"), name = "i")
    private float sandek$applyDaggerDamage(float value, @Local(argsOnly = true) Entity target) {
        if (target instanceof HostileEntity mobEntity && getMainHandStack().getItem() instanceof DaggerItem) {
            if (mobEntity.getTarget() == null || mobEntity.getTarget() == this) {
                this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, this.getSoundCategory(), 1.0F, 1.0F);
                this.addCritParticles(target);
                return value * 10;
            }
        }
        return value;
    }

    @ModifyArg(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/entity/damage/DamageSource;F)Z", ordinal = 0), index = 1)
    private float sandek$modify(float amount, @Local(argsOnly = true) Entity target) {
        if (getMainHandStack().getItem() instanceof ToolItem toolItem) {
            if (toolItem.getMaterial() == ExtraToolMaterials.SILVER
                    && target.getType().isIn(EntityTypeTags.SENSITIVE_TO_SMITE)) {
                amount += 2.5f;
            }
        }
        return amount;
    }

    @Inject(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;dropShoulderEntities()V"))
    private void sandek$resetHealTickTimer(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        ((HungerAccessor) hungerManager).setHealTickTimer(0);
    }

    @ModifyVariable(method = "damage", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;dropShoulderEntities()V"), argsOnly = true, index = 2)
    private float sandek$modifyDamageAmount(float amount) {
        float decrementAmount = 0;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (getEquippedStack(slot).getItem() instanceof ArmorItem armorItem && armorItem.getMaterial() == ExtraArmorMaterials.SILVER) {
                decrementAmount += 2.5f;
            }
        }

        if (decrementAmount > 0) {
            return amount - decrementAmount;
        }
        return amount;
    }

    @Inject(method = "readCustomDataFromNbt", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/PlayerEntity;abilities:Lnet/minecraft/entity/player/PlayerAbilities;"))
    private void sandek$readNbt(NbtCompound nbt, CallbackInfo ci) {
        sandek$maxHealth = nbt.getInt(MAX_HEALTH_KEY);
        sandek$nutritionManager.readNbt(nbt);
    }

    @Inject(method = "writeCustomDataToNbt", at = @At(value = "FIELD", target = "Lnet/minecraft/entity/player/PlayerEntity;abilities:Lnet/minecraft/entity/player/PlayerAbilities;"))
    private void sandek$writeNbt(NbtCompound nbt, CallbackInfo ci) {
        nbt.putInt(MAX_HEALTH_KEY, sandek$maxHealth);
        sandek$nutritionManager.writeNbt(nbt);
    }

    @Inject(method = "addExperience", at = @At("TAIL"))
    private void sandek$addExperience(int experience, CallbackInfo ci) {
        var attribute = getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        Identifier attributeModifierId = Identifier.of(Sandek.ID, "attack_damage_addition");
        if (attribute != null) {
            attribute.removeModifier(attributeModifierId);
            attribute.addPersistentModifier(
                    new EntityAttributeModifier(attributeModifierId, 0.05 * experienceLevel, EntityAttributeModifier.Operation.ADD_VALUE));
        }
    }

    @ModifyVariable(method = "addExhaustion", at = @At("HEAD"), argsOnly = true)
    private float sandek$applyMultiplier(float value) {
        RegistryEntry<Biome> biomeAtPlayer = getWorld().getBiome(getBlockPos());
        if (isTouchingWater()) {
            if (biomeAtPlayer.isIn(ConventionalBiomeTags.IS_ICY))
                value *= (1 + 0.5f * (isSubmergedInWater() ? 2 : 1));
            else if (biomeAtPlayer.isIn(ConventionalBiomeTags.IS_COLD))
                value *= (1 + 0.25f * (isSubmergedInWater() ? 2 : 1));
        } else if (isBeingRainedOn()) value *= (1 + 0.25f);
        return value;
    }

    @Inject(method = "addExhaustion", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/HungerManager;addExhaustion(F)V"))
    private void sandek$exhaustOther(float exhaustion, CallbackInfo ci) {
        sandek$nutritionManager.addExhaustion(exhaustion);
    }

    @Redirect(method = "canConsume", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/HungerManager;isNotFull()Z"))
    private boolean sandek$canConsume(HungerManager instance) {
        return instance.getFoodLevel() < ((HungerAccessor) instance).getMaxHunger();
    }

    @Inject(method = "eatFood", at = @At("HEAD"))
    private void sandek$eatOther(World world, ItemStack stack, FoodComponent foodComponent, CallbackInfoReturnable<ItemStack> cir) {
        SandekNutritionManager.FoodNutritions foodNutritions = SandekNutritionManager.getNutritions(stack.getItem());
        if (foodNutritions == null) return;

        sandek$nutritionManager.replenish(foodNutritions);
        if (sandek$nutritionManager.getGlycemia() >= 360 && foodNutritions.sugar() > 20) {
            StatusEffectInstance nauseaEffect = new StatusEffectInstance(StatusEffects.NAUSEA, 4000, 2);
            addStatusEffect(nauseaEffect);
        }
    }

    @ModifyReturnValue(method = "getBlockInteractionRange", at = @At("TAIL"))
    private double sandek$getBlockInteractionRange(double original) {
        double d = getAttributes().hasModifierForAttribute(EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE, SandekInteractionRangeManager.BLOCK_INTERACTION_RANGE_MODIFIER_ID) ?
                getAttributes().getModifierValue(EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE, SandekInteractionRangeManager.BLOCK_INTERACTION_RANGE_MODIFIER_ID)
                : 0;
        if (isCreative() || isSpectator()) d = 4;
        if (getAttributeBaseValue(EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE) == 4.5) {
            return 2.75 + d;
        } else {
            return original;
        }
    }

    @ModifyReturnValue(method = "getEntityInteractionRange", at = @At("TAIL"))
    private double sandek$getEntityInteractionRange(double original) {
        double d = getAttributes().hasModifierForAttribute(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE, SandekInteractionRangeManager.ENTITY_INTERACTION_RANGE_MODIFIER_ID) ?
                getAttributes().getModifierValue(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE, SandekInteractionRangeManager.ENTITY_INTERACTION_RANGE_MODIFIER_ID)
                : 0;
        if (isCreative() || isSpectator()) d = 4;
        if (getAttributeBaseValue(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE) == 3.0) {
            return 1.55 + d;
        } else {
            return original;
        }
    }

    @Override
    protected void damageEquipment(DamageSource source, float amount, EquipmentSlot... slots) {
        if (!(amount <= 0.0F)) {
            int equippedSlotCount = Math.toIntExact(Arrays.stream(slots).filter(equipmentSlot -> !getEquippedStack(equipmentSlot).isEmpty()).count());
            if (equippedSlotCount == 0) return;
            double max = Arrays.stream(slots)
                    .map(equipmentSlot -> getEquippedStack(equipmentSlot).getItem() instanceof ArmorItem armorItem ? armorItem.getType().getMaxDamage(1) : 0)
                    .max(Integer::compareTo)
                    .orElse(1);

            for (EquipmentSlot equipmentSlot : slots) {
                ItemStack itemStack = this.getEquippedStack(equipmentSlot);
                if (itemStack.getItem() instanceof ArmorItem armorItem
                        && random.nextDouble() < armorItem.getType().getMaxDamage(1) / (max * (equippedSlotCount + 3) / 4)
                        && itemStack.takesDamageFrom(source)) {
                    int i = (int) Math.max(1.0F, MathHelper.ceil(amount / armorItem.getType().getMaxDamage(1)));
                    if (i <= 0) continue;
                    itemStack.damage(i, this, equipmentSlot);
                }
            }
        }
    }

    @Override
    protected void consumeItem() {
        super.consumeItem();

        if (!getWorld().isClient && !isCreative()) {
            sandek$hostileEntities$iterator.addAll(getWorld().getEntitiesByClass(HostileEntity.class, getBoundingBox(getPose()).expand(16, 8, 16),
                    hostileEntity -> hostileEntity.getTarget() == null));
        }
    }

    @Override
    public void sandek$resetLastUsedTicks() {
        sandek$lastUsedTicks = 0;
    }

    @Override
    public int sandek$getLastUsedTicks() {
        return sandek$lastUsedTicks;
    }

    @Override
    public int sandek$getMaxHealth() {
        return sandek$maxHealth;
    }

    @Override
    public SandekNutritionManager getNutritionManager() {
        return sandek$nutritionManager;
    }

    @Override
    public CraftingHandler getCraftingHandler() {
        return craftingHandler;
    }
}
