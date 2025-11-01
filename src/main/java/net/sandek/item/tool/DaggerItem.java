package net.sandek.item.tool;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.BlockHardness;

public class DaggerItem extends SwordItem {
    public DaggerItem(ToolMaterial toolMaterial, Settings settings) {
        super(toolMaterial, settings);
    }

    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        stack.damage((int) (BlockHardness.get(state, world) * 100), miner, EquipmentSlot.MAINHAND);
        return true;
    }

    @Override
    public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) {
        float f = super.getBonusAttackDamage(target, baseAttackDamage, damageSource);

        Entity attacker = damageSource.getAttacker();
        if (attacker instanceof PlayerEntity player && target instanceof HostileEntity mobEntity && !(this instanceof KnifeItem)) {
            if (mobEntity.getTarget() == null || mobEntity.getTarget() != damageSource.getAttacker() || !mobEntity.canSee(mobEntity.getTarget())) {
                player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, player.getSoundCategory(), 1.0F, 1.0F);
                player.addCritParticles(target);
                f += baseAttackDamage * 2.5f;
            }
        }
        return f;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        return TypedActionResult.pass(user.getStackInHand(hand));
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.damage(200, attacker, EquipmentSlot.MAINHAND);
    }
}
