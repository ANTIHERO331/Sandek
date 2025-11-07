package net.sandek.mixin.item;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.api.TickedUsage;
import net.sandek.block.BlockHardness;
import net.sandek.entity.effect.SandekStatusEffects;
import net.sandek.item.tool.ExtraToolMaterials;
import net.sandek.world.SandekGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Redirect(method = "postMine", at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/ToolComponent;damagePerBlock()I", ordinal = 1))
    private int sandek$damageOther(ToolComponent instance, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) BlockPos pos) {
        if (BlockHardness.isPortable(state)) return 0;

        if (instance.damagePerBlock() == 1) return (int) (BlockHardness.get(state, world, pos) * 100);
        else return instance.damagePerBlock();
    }

    @Inject(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;canConsume(Z)Z"), cancellable = true)
    private void sandek$checkUsage(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir, @Local FoodComponent foodComponent) {
        if (user.hasStatusEffect(StatusEffects.NAUSEA)) {
            cir.setReturnValue(TypedActionResult.pass(user.getStackInHand(hand)));
            return;
        }

        if (foodComponent != null && ((TickedUsage) user).sandek$getLastUsedTicks() <= world.getGameRules().getInt(SandekGameRules.CONSUMING_COOLDOWN)) {
            cir.setReturnValue(TypedActionResult.pass(user.getStackInHand(hand)));
            return;
        }
    }

    @Redirect(method = "getMaxUseTime", at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/FoodComponent;getEatTicks()I"))
    private int sandek$checkStatusEffect(FoodComponent instance, @Local(argsOnly = true) LivingEntity user) {
        int i = instance.getEatTicks();
        if (user.hasStatusEffect(SandekStatusEffects.HYPERGLYCEMIA)) {
            i += 8 * (user.getStatusEffect(SandekStatusEffects.HYPERGLYCEMIA).getAmplifier() + 1);
        }
        return i;
    }

    @Inject(method = "getBonusAttackDamage", at = @At("TAIL"), cancellable = true)
    private void sandek$bonusIfSilver(Entity target, float baseAttackDamage, DamageSource damageSource, CallbackInfoReturnable<Float> cir) {
        Item item = (Item) (Object) this;
        if (item instanceof ToolItem toolItem) {
            if (toolItem.getMaterial() == ExtraToolMaterials.SILVER
                    && target.getType().isIn(EntityTypeTags.SENSITIVE_TO_SMITE)) {
                cir.setReturnValue(2.5f);
            }
        }
    }
}
