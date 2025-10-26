package net.sandek.client.screen;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.recipebook.RecipeBookProvider;
import net.minecraft.client.gui.screen.recipebook.RecipeBookWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.sandek.network.payload.s2c.*;
import net.sandek.screen.TickedCraftingScreenHandler;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class TickedCraftingScreen extends HandledScreen<TickedCraftingScreenHandler> implements RecipeBookProvider {
    public static final Identifier PROGRESS_INDICATOR = Identifier.ofVanilla("crafting/progress_indicator");
    public static final Identifier PLAYER_PROGRESS_INDICATOR = Identifier.ofVanilla("crafting/player_progress_indicator");
    private static final Identifier TEXTURE = Identifier.ofVanilla("textures/gui/container/crafting_table.png");
    private final RecipeBookWidget recipeBook = new RecipeBookWidget();
    private TexturedButtonWidget recipeBookWidget;
    private boolean narrow;
    private boolean craftingFlag = false;
    private boolean paused = false;
    private int craftingTicks = 0;
    private int craftingTableLevel = -1;
    private int currentRecipeLevel = -1;
    private int totalCraftingTicks = 0;
    private int screenTicks;

    public TickedCraftingScreen(TickedCraftingScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    private void initPacketReceivers() {
        ClientPlayNetworking.registerGlobalReceiver(CraftingScreenOpenPayload.ID, (payload, context) -> {
            client.execute(() -> this.craftingTableLevel = payload.craftingTableLevel());
        });
        ClientPlayNetworking.registerGlobalReceiver(CraftingRecipeUpdatePayload.ID, (payload, context) -> {
            client.execute(() -> {
                this.currentRecipeLevel = payload.currentRecipeLevel();
                if (this.currentRecipeLevel == -1) craftingFlag = false;
            });
        });
        ClientPlayNetworking.registerGlobalReceiver(CraftingPausedPayload.ID, (payload, context) -> {
            client.execute(() -> paused = true);
        });
        ClientPlayNetworking.registerGlobalReceiver(CraftingInterruptedPayload.ID, (payload, context) -> {
            client.execute(() -> {
                this.craftingFlag = false;
            });
        });
        ClientPlayNetworking.registerGlobalReceiver(CraftingStartedPayload.ID, (payload, context) -> {
            client.execute(() -> {
                this.craftingFlag = true;
                this.craftingTicks = 0;
                this.totalCraftingTicks = payload.totalCraftingTicks();
                this.currentRecipeLevel = payload.currentRecipeLevel();
            });
        });
        ClientPlayNetworking.registerGlobalReceiver(CraftingFinishedPayload.ID, (payload, context) -> {
            client.execute(() -> {
                this.craftingFlag = false;
                this.craftingTicks = 0;
            });
        });
    }

    @Override
    protected void init() {
        super.init();
        this.initPacketReceivers();
        this.narrow = this.width < 379;
        this.recipeBook.initialize(this.width, this.height, this.client, this.narrow, this.handler);
        this.x = this.recipeBook.findLeftEdge(this.width, this.backgroundWidth);
        this.recipeBookWidget = new TexturedButtonWidget(this.x + 5, this.height / 2 - 49, 20, 18, RecipeBookWidget.BUTTON_TEXTURES, button -> {
            this.recipeBook.toggleOpen();
            this.x = this.recipeBook.findLeftEdge(this.width, this.backgroundWidth);
            button.setPosition(this.x + 5, this.height / 2 - 49);
        });
        this.addDrawableChild(recipeBookWidget);
        this.addSelectableChild(this.recipeBook);
        this.titleX = 29;
    }

    @Override
    public void handledScreenTick() {
        screenTicks++;

        conf:
        if (craftingFlag) {
            if (paused) break conf;

            craftingTicks++;
            if (craftingTicks > totalCraftingTicks) {
                craftingTicks = 0;
            }
        } else craftingTicks = 0;

        super.handledScreenTick();
        this.recipeBook.update();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (this.recipeBook.isOpen() && this.narrow) {
            this.renderBackground(context, mouseX, mouseY, delta);
            this.recipeBook.render(context, mouseX, mouseY, delta);
        } else {
            super.render(context, mouseX, mouseY, delta);
            this.recipeBook.render(context, mouseX, mouseY, delta);
            this.recipeBook.drawGhostSlots(context, this.x, this.y, true, delta);
        }
        this.drawMouseoverTooltip(context, mouseX, mouseY);
        this.recipeBook.drawTooltip(context, this.x, this.y, mouseX, mouseY);

        drawProgressData(context, mouseX, mouseY);
    }

    protected void drawProgressData(DrawContext context, int mouseX, int mouseY) {
        if (craftingFlag && super.isPointWithinBounds(this.x + 90, this.y + 35, 22, 15, this.x + mouseX, this.y + mouseY)) {
            MutableText progress = Text.translatable("crafting.sandek.progress")
                    .append(Text.literal(MathHelper.floor( (float) craftingTicks / totalCraftingTicks * 100f) + "%")
                            .styled(style -> style.withColor(0xD8FD05)) // used prev: 0x08E977
                    );

            List<Text> tooltipNormal = List.of(Text.translatable("crafting.sandek.progress_hint"));
            List<Text> tooltipDetailed = List.of(
                    Text.translatable("crafting.sandek.progress_hint_detailed"),
                    progress,
                    Text.translatable("crafting.sandek.current_ticks", craftingTicks),
                    Text.translatable("crafting.sandek.total_ticks", totalCraftingTicks)
            );
            context.drawTooltip(this.textRenderer, hasShiftDown() ? tooltipDetailed : tooltipNormal, mouseX, mouseY);
        }
    }

    @Override
    protected List<Text> getTooltipFromItem(ItemStack stack) {
        List<Text> tooltip = super.getTooltipFromItem(stack);
        if (handler.getCursorStack().isEmpty() && this.focusedSlot != null && this.focusedSlot.hasStack() && this.focusedSlot.getIndex() == 0) {
            if (currentRecipeLevel != -1 && currentRecipeLevel > craftingTableLevel) tooltip.add(TickedCraftingScreenHandler.LOW_LEVEL_HINT);
        }
        return tooltip;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int i = this.x;
        int j = (this.height - this.backgroundHeight) / 2;
        context.drawTexture(TEXTURE, i, j, 0, 0, this.backgroundWidth, this.backgroundHeight);

        if (totalCraftingTicks == 0) return;
        int progress = MathHelper.floor(craftingTicks * 22f / (totalCraftingTicks));

        context.drawGuiTexture(PROGRESS_INDICATOR, 22, 16, 0, 0, this.x + 90, this.y + 35, progress, 16);
    }

    @Override
    public void close() {
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingScreenOpenPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingRecipeUpdatePayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingPausedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingInterruptedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingStartedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingFinishedPayload.PAYLOAD_ID);

        craftingFlag = false;
        craftingTicks = 0;
        craftingTableLevel = -1;
        currentRecipeLevel = -1;
        totalCraftingTicks = 0;
        super.close();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_TAB && this.recipeBookWidget != null) {
            recipeBookWidget.playDownSound(client.getSoundManager());
            recipeBookWidget.onPress();
            return true;
        }
        return this.recipeBook.keyPressed(keyCode, scanCode, modifiers) || super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        return this.recipeBook.charTyped(chr, modifiers) || super.charTyped(chr, modifiers);
    }

    @Override
    protected boolean isPointWithinBounds(int x, int y, int width, int height, double pointX, double pointY) {
        return (!this.narrow || !this.recipeBook.isOpen()) && super.isPointWithinBounds(x, y, width, height, pointX, pointY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.recipeBook.mouseClicked(mouseX, mouseY, button)) {
            this.setFocused(this.recipeBook);
            return true;
        } else return this.narrow && this.recipeBook.isOpen() || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) {
        super.onMouseClick(slot, slotId, button, actionType);
        this.recipeBook.slotClicked(slot);
    }

    @Override
    protected boolean isClickOutsideBounds(double mouseX, double mouseY, int left, int top, int button) {
        boolean bl = mouseX < left || mouseY < top || mouseX >= left + this.backgroundWidth || mouseY >= top + this.backgroundHeight;
        return this.recipeBook.isClickOutsideBounds(mouseX, mouseY, this.x, this.y, this.backgroundWidth, this.backgroundHeight, button) && bl;
    }

    @Override
    public void refreshRecipeBook() {
        this.recipeBook.refresh();
    }

    @Override
    public RecipeBookWidget getRecipeBookWidget() {
        return this.recipeBook;
    }
}
