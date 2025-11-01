package net.sandek.mixin.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.world.World;
import net.sandek.item.Parryable;
import net.sandek.item.tool.ExtraToolMaterials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(AxeItem.class)
public abstract class AxeItemMixin extends MiningToolItem implements Parryable {
    private AxeItemMixin(ToolMaterial material, TagKey<Block> effectiveBlocks, Settings settings) {
        super(material, effectiveBlocks, settings);
    }

    @Inject(method = "useOnBlock", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$checkMaterial(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        switch (getMaterial()) {
            case ExtraToolMaterials.FLINT -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.OBSIDIAN -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.OXIDIZED_COPPER -> cir.setReturnValue(ActionResult.PASS);
            case ExtraToolMaterials.RUSTED_IRON -> cir.setReturnValue(ActionResult.PASS);
            default -> {}
        }
    }

    @ModifyConstant(method = "useOnBlock", constant = @Constant(intValue = 1))
    private int sandek$getDamageAmount(int constant) {
        return 100;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        ItemStack otherStack = user.getStackInHand(hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        if (otherStack.isEmpty() || !(otherStack.getItem() instanceof ShieldItem)) {
            user.setCurrentHand(hand);
            return TypedActionResult.consume(itemStack);
        }
        return TypedActionResult.pass(itemStack);
    }

    @Override
    public float getMiningSpeed(ItemStack stack, BlockState state) {
        if (state.isIn(BlockTags.AXE_MINEABLE)) {
            return super.getMiningSpeed(stack, state) * (state.isIn(BlockTags.LOGS) ? 2 : 3);
        } else return super.getMiningSpeed(stack, state);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);
        tooltip.add(Text.translatable("tooltip.sandek.axe.critical_multiplier").formatted(Formatting.GRAY));
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.BLOCK;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 72000;
    }

    @Override
    public float getDamageDecreaseRate(Entity attacker) {
        return 0.5f;
    }

    @Override
    public int getBlockingDelay(ItemStack stack) {
        return 0;
    }

    @Override
    public SoundEvent getBlockingSound() {
        return SoundEvents.ENTITY_PLAYER_HURT;
    }
}
