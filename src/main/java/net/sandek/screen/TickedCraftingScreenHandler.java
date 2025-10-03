package net.sandek.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.*;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.World;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.crafting.CraftingHandler;
import net.sandek.crafting.ItemDifficulty;
import net.sandek.main.Sandek;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class TickedCraftingScreenHandler extends AbstractRecipeScreenHandler<CraftingRecipeInput, CraftingRecipe> {
    public static final MutableText LOW_LEVEL_HINT = Text.translatable(Util.createTranslationKey("screen", Identifier.of(Sandek.ID, "needs_higher_level"))).formatted(Formatting.GOLD);
    public static final MutableText CRAFTING_TABLE_REQUIRY_HINT = Text.translatable(Util.createTranslationKey("screen", Identifier.of(Sandek.ID, "needs_crafting_table"))).formatted(Formatting.GOLD);
    public static final int RESULT_SLOT_INDEX = 0;
    public static final int INPUT_START = 1;
    public static final int INPUT_END = 10;
    public static final int INVENTORY_START = 10;
    public static final int INVENTORY_END = 37;
    public static final int HOTBAR_START = 37;
    public static final int HOTBAR_END = 46;
    private final RecipeInputInventory input = new CraftingInventory(this, 3, 3);
    private final CraftingResultInventory result = new CraftingResultInventory();
    private final ScreenHandlerContext context;
    private final PlayerEntity player;
    private final CraftingHandler craftingHandler;
    private final ItemDifficulty.Calculator calculator;
    private final int level;
    private boolean filling;

    public TickedCraftingScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, -1, playerInventory, ScreenHandlerContext.EMPTY);
    }

    public TickedCraftingScreenHandler(int syncId, int level, PlayerInventory playerInventory, ScreenHandlerContext context) {
        super(SandekScreenHandlerTypes.TICKED_CRAFTING, syncId);
        this.context = context;
        this.player = playerInventory.player;
        this.level = level;

        // append slots
        this.addSlot(new CraftingResultSlot(playerInventory.player, this.input, this.result, RESULT_SLOT_INDEX, 124, 35));
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                this.addSlot(new Slot(this.input, j + i * 3, 30 + j * 18, 17 + i * 18)); // input
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 9; j++)
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18)); // inventory
        for (int i = 0; i < 9; i++) this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142)); // hotbar

        this.calculator = ItemDifficulty.Calculator.create(this.result, this.input);

        this.craftingHandler = ((PlayerDataAccessor) player).getCraftingHandler();
    }

    @Override
    public void onContentChanged(Inventory inventory) {
        super.onContentChanged(inventory);
        if (!player.getWorld().isClient) craftingHandler.onCraftInputContentChanged(player.getWorld(), input);

        if (filling) return;
        this.context.run((world, pos) -> CraftingScreenHandler.updateResult(this, world, this.player, this.input, this.result, null));
    }

    @Override
    public void onInputSlotFillStart() {
        this.filling = true;
    }

    @Override
    public void onInputSlotFillFinish(RecipeEntry<CraftingRecipe> recipe) {
        this.filling = false;
        this.context.run((world, pos) -> CraftingScreenHandler.updateResult(this, world, this.player, this.input, this.result, recipe));
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        if (slotIndex == RESULT_SLOT_INDEX) {
            if (!player.getWorld().isClient && !craftingHandler.getCraftingFlag())
                craftingHandler.tryStartNewCycle(
                        getRecipeForInput(player.getWorld(), input.createRecipeInput()),
                        calculator,
                        actionType,
                        button
                );
            return;
        }

        super.onSlotClick(slotIndex, button, actionType, player);
    }

    public static RecipeEntry<CraftingRecipe> getRecipeForInput(World world, CraftingRecipeInput input) {
        return world.getRecipeManager().getFirstMatch(RecipeType.CRAFTING, input, world).orElse(null);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.craftingHandler.close();
        this.context.run((world, pos) -> this.dropInventory(player, this.input));
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack itemStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot.hasStack()) {
            ItemStack stackInSlot = slot.getStack();
            itemStack = stackInSlot.copy();
            if (slotIndex == RESULT_SLOT_INDEX) {
                this.context.run((world, pos) -> stackInSlot.getItem().onCraftByPlayer(stackInSlot, world, player));

                int maxCount = stackInSlot.getItem().getMaxCount();
                if (stackInSlot.getCount() > maxCount) {

                    while (stackInSlot.getCount() > maxCount) {
                        ItemStack splittedStack = stackInSlot.split(maxCount);
                        if (!this.insertItem(splittedStack, INPUT_END, HOTBAR_END, true))
                            return ItemStack.EMPTY;
                        slot.onQuickTransfer(splittedStack, itemStack);
                    }
                }

                if (!this.insertItem(stackInSlot, INPUT_END, HOTBAR_END, true)) return ItemStack.EMPTY;

                slot.onQuickTransfer(stackInSlot, itemStack);
            } else if (slotIndex >= INPUT_END && slotIndex < HOTBAR_END) {
                if (!this.insertItem(stackInSlot, INPUT_START, INPUT_END, false))
                    if (slotIndex < INVENTORY_END) {
                        if (!this.insertItem(stackInSlot, HOTBAR_START, HOTBAR_END, false))
                            return ItemStack.EMPTY;
                    } else if (!this.insertItem(stackInSlot, INVENTORY_START, INVENTORY_END, false))
                        return ItemStack.EMPTY;
            } else if (!this.insertItem(stackInSlot, INPUT_END, HOTBAR_END, false)) return ItemStack.EMPTY;

            if (stackInSlot.isEmpty()) slot.setStack(ItemStack.EMPTY);
            else slot.markDirty();

            if (stackInSlot.getCount() == itemStack.getCount()) return ItemStack.EMPTY;

            slot.onTakeItem(player, stackInSlot);
            if (slotIndex == 0) player.dropItem(stackInSlot, false);
        }

        return itemStack;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        MutableBoolean returnValue = new MutableBoolean(false);
        this.context.run((world, pos) -> returnValue.setValue(world.getBlockState(pos.up()).isAir()));
        return returnValue.booleanValue();
    }

    @Override
    public void populateRecipeFinder(RecipeMatcher finder) {
        this.input.provideRecipeInputs(finder);
    }

    @Override
    public void clearCraftingSlots() {
        this.input.clear();
        this.result.clear();
    }

    @Override
    public boolean matches(RecipeEntry<CraftingRecipe> recipe) {
        return recipe.value().matches(this.input.createRecipeInput(), this.player.getWorld());
    }

    @Override
    public int getCraftingResultSlotIndex() {
        return RESULT_SLOT_INDEX;
    }

    @Override
    public int getCraftingWidth() {
        return this.input.getWidth();
    }

    @Override
    public int getCraftingHeight() {
        return this.input.getHeight();
    }

    @Override
    public int getCraftingSlotCount() {
        return 10;
    }

    @Override
    public RecipeBookCategory getCategory() {
        return RecipeBookCategory.CRAFTING;
    }

    @Override
    public boolean canInsertIntoSlot(int index) {
        return index != this.getCraftingResultSlotIndex();
    }

    public RecipeInputInventory getCraftingInput() {
        return input;
    }

    public CraftingResultInventory getCraftingResult() {
        return result;
    }

    public int getLevel() {
        return level;
    }
}
