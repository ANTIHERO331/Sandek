package net.sandek.client.screen;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.AbstractFurnaceScreen;
import net.minecraft.client.gui.screen.recipebook.AbstractFurnaceRecipeBookScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.sandek.block.entity.AbstractLeveledFurnaceBlockEntity;
import net.sandek.crafting.RecipeProperties;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.main.Sandek;
import net.sandek.network.payload.s2c.FurnaceLevelPayload;
import net.sandek.screen.AbstractLeveledFurnaceScreenHandler;

import java.util.List;
import java.util.Optional;

public abstract class AbstractLeveledFurnaceScreen<T extends AbstractLeveledFurnaceScreenHandler> extends AbstractFurnaceScreen<T> {
    private int furnaceLevel = -1;
    private int currentRecipeLevel = -1;
    private int fuelHeatLevel = -1;

    public AbstractLeveledFurnaceScreen(T handler, AbstractFurnaceRecipeBookScreen recipeBook, PlayerInventory inventory, Text title, Identifier background, Identifier litProgressTexture, Identifier burnProgressTexture) {
        super(handler, recipeBook, inventory, title, background, litProgressTexture, burnProgressTexture);
//        ClientPlayNetworking.registerGlobalReceiver(FurnaceDataPayload.ID, (payload, context) -> {
//            client.execute(() -> {
//                if (furnaceLevel == -1 || furnaceLevel != payload.furnaceLevel()) furnaceLevel = payload.furnaceLevel();
//                if (currentRecipeLevel == -1 || currentRecipeLevel != payload.currentRecipeLevel()) currentRecipeLevel = payload.currentRecipeLevel();
//                if (fuelHeatLevel == -1 || fuelHeatLevel != payload.fuelHeatLevel()) fuelHeatLevel = payload.fuelHeatLevel();
//            });
//        });
        ClientPlayNetworking.registerGlobalReceiver(FurnaceLevelPayload.ID, (payload, context) -> {
            client.execute(() -> {
                if (furnaceLevel == -1) {
                    furnaceLevel = payload.furnaceLevel();
                    if (furnaceLevel == -1) {
                        Sandek.LOGGER.info("Synchonized a invalid furnaceLevel");
                    }
                }
            });
        });
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void handledScreenTick() {
        super.handledScreenTick();
    }

    @Override
    protected void drawMouseoverTooltip(DrawContext context, int x, int y) {
        var recipe = handler.getRecipe(handler.getSlot(0).getStack());
        currentRecipeLevel = recipe == null ? -1 : RecipeProperties.getCookingRecipeLevel(recipe.id());
        fuelHeatLevel = HeatLevels.get(handler.getSlot(1).getStack().getItem());

        if (focusedSlot != null && focusedSlot.getIndex() == 1 && !handler.getCursorStack().isEmpty() && handler.isFuel(handler.getCursorStack())) {
            ItemStack fuelStack = focusedSlot.getStack();

            if (fuelStack.isEmpty()) {
                if (!canInsert(handler.getCursorStack())) {
                    List<Text> tooltip = List.of(AbstractLeveledFurnaceScreenHandler.HEAT_LEVEL_TOO_HIGH);
                    context.drawTooltip(this.textRenderer, tooltip, Optional.empty(), x, y);
                }
            }
        }

        if (recipe != null && !handler.getSlot(1).getStack().isEmpty() &&
                isPointWithinBounds(this.x + 80, this.y + 35, 22, 16, this.x + x, this.y + y)) {
            List<Text> tooltip = List.of(AbstractLeveledFurnaceScreenHandler.HEAT_LEVEL_TOO_LOW);
            if (!canCook()) context.drawTooltip(this.textRenderer, tooltip, Optional.empty(), x, y);
        }

        super.drawMouseoverTooltip(context, x, y);
    }

    @Override
    protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) {
        if (slot != null) {
            ItemStack cursorStack = handler.getCursorStack();
            ItemStack slotStack = slot.getStack();
            if (slot.getIndex() == 1 && AbstractLeveledFurnaceBlockEntity.canUseAsFuel(cursorStack)) {
                if (!canInsert(cursorStack)) return;
            }
        }

        super.onMouseClick(slot, slotId, button, actionType);
    }

    @Override
    public void close() {
        ClientPlayNetworking.unregisterGlobalReceiver(FurnaceLevelPayload.PAYLOAD_ID);

        furnaceLevel = -1;
        currentRecipeLevel = -1;
        fuelHeatLevel = -1;
        super.close();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private boolean canInsert(ItemStack stack) {
        return furnaceLevel != -1 && HeatLevels.get(stack.getItem()) <= furnaceLevel;
    }

    private boolean canCook() {
        return currentRecipeLevel != -1 && fuelHeatLevel != -1 && fuelHeatLevel >= currentRecipeLevel;
    }
}
