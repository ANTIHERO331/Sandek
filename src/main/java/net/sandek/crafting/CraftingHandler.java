package net.sandek.crafting;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.sandek.mixin.screen.CraftingResultInventoryAccessor;
import net.sandek.network.payload.*;
import net.sandek.screen.TickedCraftingScreenHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/*
* Singleton for each player.
*/
public class CraftingHandler {
    public static final Logger LOGGER = LoggerFactory.getLogger(CraftingHandler.class);
    public static final Map<Identifier, CraftingProperties> CRAFTING_HISTORY = Maps.newLinkedHashMap();
    private final PlayerEntity player;
    private final PropertyDelegate propertyDelegate;
    private BiConsumer<ItemStack, SlotActionType> moveStackFunction = null;
    private ScreenHandler openedScreenHandler;
    private int currentCraftingTableLevel = 0;
    private int currentActiveRecipeLevel = -1;
    private int craftingTicks = 0;
    private int totalCraftingTicks = 0;
    private int button = -1;
    private boolean craftingFlag = false;
    private boolean craftAll = false;
    private boolean paused = false;
    private RecipeInputInventory inputInventory = null;
    private CraftingResultInventory resultInventory = null;
    private RecipeEntry<CraftingRecipe> currentActiveRecipe = null;
    private SlotActionType slotActionType = null;

    public CraftingHandler(PlayerEntity player, PropertyDelegate propertyDelegate) {
        this.player = player;
        this.openedScreenHandler = player.playerScreenHandler;
        this.propertyDelegate = propertyDelegate;
    }

    public void tickCycle() {
        if (paused) return;

        craftingTicks++;
        if (craftingTicks > totalCraftingTicks) {
            craft();
            postProcessCrafting();
            craftingTicks = 0;
        }
    }

    public boolean canTickCycle() {
        return currentActiveRecipe != null
                && totalCraftingTicks != 0
                && (player.isCreative() || player.getHungerManager().getFoodLevel() > 0 || player.getHungerManager().getSaturationLevel() > 0)
                && isLevelMatch()
                && this.craftingFlag;
    }

    public void printTryTickFailed() {
        LOGGER.info("Could not tick crafting; value:");
        LOGGER.info("currentActiveRecipe: {}", currentActiveRecipe);
        LOGGER.info("totalCraftingTicks: {}", totalCraftingTicks);
        LOGGER.info("isLevelMatch(): {}", isLevelMatch());
        LOGGER.info("this.craftingFlag: {}", this.craftingFlag);
    }

    public boolean interruptCycle() {
        if (craftingTicks == 0 && craftingFlag) return false;

        craftingTicks = 0;
        craftingFlag = false;
        return true;
    }

    public void pauseCycle() {
        paused = true;
        if (!player.getWorld().isClient) ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingPausedPayload());
    }

    public void postProcessCrafting() {
        if (craftAll) {
            craftingFlag = true;
        } else {
            craftingFlag = false;
            totalCraftingTicks = 0;
            this.onCycleFinished();
        }
    }

    public void craft() {
        ItemStack resultStack = currentActiveRecipe.value().craft(inputInventory.createRecipeInput(), player.getWorld().getRegistryManager());

        Slot slot = openedScreenHandler.getSlot(0);
        forEachStack(resultStack, slotActionType, moveStackFunction);
        if (slot instanceof CraftingResultSlot resultSlot) resultSlot.onTakeItem(player, resultStack);

        CraftingScreenHandler.updateResult(openedScreenHandler, player.getWorld(), player, inputInventory, resultInventory, currentActiveRecipe);
        LOGGER.info("Crafted recipe");
    }

    public void onScreenHandlerClose(PlayerScreenHandler screenHandler) {
        this.inputInventory = screenHandler.getCraftingInput();
        this.resultInventory = ((CraftingResultInventoryAccessor) screenHandler).getCraftingResult();
        this.currentCraftingTableLevel = 0;
        this.openedScreenHandler = screenHandler;
        this.moveStackFunction = (stack, slotActionType) -> {
            if (slotActionType == SlotActionType.THROW) {
                player.dropStack(stack, player.getEyeHeight(player.getPose()));
            } else {
                if (!screenHandler.insertItem(stack, PlayerScreenHandler.INVENTORY_START, PlayerScreenHandler.HOTBAR_END, true)) {
                    player.dropStack(stack, player.getEyeHeight(player.getPose()));
                }
            }
        };
    }

    public void onScreenHandlerOpen(TickedCraftingScreenHandler screenHandler) {
        this.inputInventory = screenHandler.getCraftingInput();
        this.resultInventory = screenHandler.getCraftingResult();
        this.currentCraftingTableLevel = screenHandler.getLevel();
        this.openedScreenHandler = screenHandler;
        this.moveStackFunction = (stack, slotActionType) -> {
            if (slotActionType == SlotActionType.THROW) {
                player.dropStack(stack, player.getEyeHeight(player.getPose()));
            } else {
                if (!screenHandler.insertItem(stack, TickedCraftingScreenHandler.INVENTORY_START, TickedCraftingScreenHandler.HOTBAR_END, true)) {
                    player.dropStack(stack, player.getEyeHeight(player.getPose()));
                }
            }
        };
        if (!player.getWorld().isClient) ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingScreenOpenPayload(currentCraftingTableLevel));
    }

    public void tryStartNewCycle(RecipeEntry<CraftingRecipe> recipeEntry, ItemDifficulty.Calculator calculator, SlotActionType slotActionType, int button) {
        if (craftingFlag) {
            LOGGER.info("Crafting Handler has ticking cycle");
            return;
        }

        if (!player.isCreative() && player.getHungerManager().getFoodLevel() <= 0 && player.getHungerManager().getSaturationLevel() <= 0) {
            LOGGER.info("Player is unable to craft");
            return;
        }

        if (recipeEntry == null) return;
        this.currentActiveRecipeLevel = RecipeProperties.getCraftingRecipeLevel(recipeEntry.id());

        if (!isLevelMatch()) {
            LOGGER.info("Current recipe level is too high: [{}:{}] is greater than {}", recipeEntry.id(), currentActiveRecipeLevel, currentCraftingTableLevel);
            if (player.getWorld().isClient) ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingRecipeUpdatePayload(this.currentActiveRecipeLevel));
            return;
        }

        this.craftingFlag = true;

        this.craftingTicks = 0;
        this.currentActiveRecipe = recipeEntry;

        double totalCraftingTick = calculator.calculateTotalCraftingTick(player.experienceLevel);
        if (currentCraftingTableLevel > 1) totalCraftingTick /= 1.2;
        if (player.isCreative()) totalCraftingTick = 20;
        this.totalCraftingTicks = MathHelper.ceil(totalCraftingTick);

        this.slotActionType = slotActionType;
        this.button = button;
        this.craftAll = slotActionType == SlotActionType.QUICK_MOVE;

        this.onCycleStart();
        CRAFTING_HISTORY.put(recipeEntry.id(), new CraftingProperties(new Date(), 0));
    }

    public void onCraftInputContentChanged(World world, RecipeInputInventory changedInputInventory) {
        if (player.getWorld().isClient) return;
        RecipeEntry<CraftingRecipe> changedRecipeEntry = world.getRecipeManager().getFirstMatch(RecipeType.CRAFTING, changedInputInventory.createRecipeInput(), world).orElse(null);
        if (changedRecipeEntry == null) {
            this.stopCycle();
            this.currentActiveRecipe = null;
            ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingInterruptedPayload());
        } else if (this.currentActiveRecipe != null && !changedRecipeEntry.equals(this.currentActiveRecipe)) {
            this.stopCycle();
            this.currentActiveRecipe = changedRecipeEntry;
            ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingInterruptedPayload());
        }
        this.currentActiveRecipeLevel = changedRecipeEntry == null ? -1 : RecipeProperties.getCraftingRecipeLevel(changedRecipeEntry.id());
        ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingRecipeUpdatePayload(this.currentActiveRecipeLevel));
    }

    public void onCycleFinished() {
        if (player.getWorld().isClient) return;
        ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingFinishedPayload());
    }

    public void onCycleStart() {
        if (player.getWorld().isClient) return;
        ServerPlayNetworking.send((ServerPlayerEntity) player, new CraftingStartedPayload(totalCraftingTicks, this.currentActiveRecipeLevel));
    }

    public void stopCycle() {
        if (!craftingFlag) {
            return;
        }

        this.craftingTicks = 0;
        this.totalCraftingTicks = 0;
        this.button = -1;
        this.craftingFlag = false;
        this.craftAll = false;
        this.currentActiveRecipe = null;
        this.slotActionType = null;
    }

    public void close() {
        this.stopCycle();
        this.paused = false;
        this.currentCraftingTableLevel = 0;
        this.currentActiveRecipeLevel = -1;
//        resetPropertyDelegate();
    }

    public void resetPropertyDelegate() {
        for (int i = 0; i < propertyDelegate.size(); i++) {
            propertyDelegate.set(i, 0);
        }
    }

    public boolean getCraftingFlag() {
        return craftingFlag;
    }

    public boolean isLevelMatch() {
        return this.currentActiveRecipeLevel != -1 && this.currentActiveRecipeLevel <= this.currentCraftingTableLevel;
    }

    public static List<ItemStack> forEachStack(ItemStack stack, SlotActionType slotActionType, BiConsumer<ItemStack, SlotActionType> iterateFunction) {
        ItemStack resultStack = stack.copy();
        if (resultStack.getCount() <= resultStack.getItem().getMaxCount()) {
            iterateFunction.accept(resultStack, slotActionType);
            return Lists.newArrayList(resultStack);
        }

        int maxCount = resultStack.getItem().getMaxCount();
        List<ItemStack> splittedStacks = Lists.newArrayList();
        while (resultStack.getCount() > maxCount) {
            ItemStack split = resultStack.split(maxCount);
            iterateFunction.accept(split, slotActionType);
            splittedStacks.add(split);
        }
        ItemStack remain = resultStack.copy();
        iterateFunction.accept(remain, slotActionType);
        return splittedStacks;
    }

    public record CraftingProperties(Date craftDate, int index) {}
}
