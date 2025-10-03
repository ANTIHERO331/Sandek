package net.sandek.mixin.screen;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.sandek.api.CraftingDataAccessor;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.crafting.CraftingHandler;
import net.sandek.crafting.ItemDifficulty;
import net.sandek.screen.TickedCraftingScreenHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerScreenHandler.class)
public abstract class PlayerScreenHandlerMixin extends AbstractRecipeScreenHandler<CraftingRecipeInput, CraftingRecipe> implements CraftingDataAccessor {
    @Shadow
    @Final
    private CraftingResultInventory craftingResult;
    @Shadow
    @Final
    private RecipeInputInventory craftingInput;
    @Shadow
    @Final
    private PlayerEntity owner;

    @Unique
    private CraftingHandler craftingHandler;
    @Unique
    private ItemDifficulty.Calculator calculator;

    public PlayerScreenHandlerMixin(ScreenHandlerType<?> screenHandlerType, int i) {
        super(screenHandlerType, i);
    }

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void agrocraft$onInit(PlayerInventory inventory, boolean onServer, PlayerEntity owner, CallbackInfo ci) {
        this.calculator = ItemDifficulty.Calculator.create(this.craftingResult, this.craftingInput);

        this.craftingHandler = ((PlayerDataAccessor) owner).getCraftingHandler();
        craftingHandler.onScreenHandlerClose((PlayerScreenHandler) (Object) this);
    }

    @Inject(method = "onContentChanged", at = @At("HEAD"))
    private void sandek$updateLastRecipe(Inventory inventory, CallbackInfo ci) {
        this.craftingHandler.onCraftInputContentChanged(owner.getWorld(), craftingInput);
    }

    @Inject(method = "onClosed", at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/PlayerScreenHandler;dropInventory(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/inventory/Inventory;)V"))
    private void agrocraft$closeUpdater(PlayerEntity player, CallbackInfo ci) {
        this.craftingHandler.close();
    }

    @Definition(id = "slot", local = @Local(type = int.class, argsOnly = true))
    @Expression("slot == 0")
    @ModifyExpressionValue(method = "quickMove", at = @At(value = "MIXINEXTRAS:EXPRESSION", ordinal = 0))
    private boolean sandek$invalidateIfBranch(boolean original) {
        return false;
    }

    @Definition(id = "equipmentSlot", local = @Local(type = EquipmentSlot.class))
    @Definition(id = "player", local = @Local(type = PlayerEntity.class, argsOnly = true))
    @Definition(id = "getPreferredEquipmentSlot", method = "Lnet/minecraft/entity/player/PlayerEntity;getPreferredEquipmentSlot(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/entity/EquipmentSlot;")
    @Definition(id = "itemStack", local = @Local(type = ItemStack.class, ordinal = 0))
    @Expression("equipmentSlot = player.getPreferredEquipmentSlot(itemStack)")
    @Inject(method = "quickMove", at = @At(value = "MIXINEXTRAS:EXPRESSION"), cancellable = true)
    private void sandek$collationStacks(PlayerEntity player, int slotIndex, CallbackInfoReturnable<ItemStack> cir,
                                        @Local(name = "itemStack") ItemStack itemStack,
                                        @Local(name = "slot2") Slot slot,
                                        @Local(name = "itemStack2") ItemStack stackInSlot) {
        if (slotIndex == 0) {
            int maxCount = stackInSlot.getItem().getMaxCount();
            if (stackInSlot.getCount() > maxCount) {
                while (stackInSlot.getCount() > maxCount) {
                    ItemStack splittedStack = stackInSlot.split(maxCount);
                    if (!this.insertItem(splittedStack, PlayerScreenHandler.INVENTORY_START, PlayerScreenHandler.HOTBAR_END, true))
                        cir.setReturnValue(ItemStack.EMPTY);
                    slot.onQuickTransfer(splittedStack, itemStack);
                }
            }
            if (!this.insertItem(stackInSlot, PlayerScreenHandler.INVENTORY_START, PlayerScreenHandler.HOTBAR_END, true)) cir.setReturnValue(ItemStack.EMPTY);

            slot.onQuickTransfer(stackInSlot, itemStack);
        }
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        if (slotIndex == getCraftingResultSlotIndex()) {
            if (!player.getWorld().isClient && !craftingHandler.getCraftingFlag())
                this.craftingHandler.tryStartNewCycle(
                        TickedCraftingScreenHandler.getRecipeForInput(player.getWorld(), craftingInput.createRecipeInput()),
                        calculator,
                        actionType,
                        button
                );
            return;
        }

        super.onSlotClick(slotIndex, button, actionType, player);
    }
}
