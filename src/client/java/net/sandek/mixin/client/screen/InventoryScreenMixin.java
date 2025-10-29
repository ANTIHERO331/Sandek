package net.sandek.mixin.client.screen;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ingame.AbstractInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.recipebook.RecipeBookProvider;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.sandek.api.PlayerDataAccessor;
import net.sandek.client.screen.PlayerStatsOverlay;
import net.sandek.client.screen.TickedCraftingScreen;
import net.sandek.entity.player.SandekNutritionManager;
import net.sandek.network.payload.c2s.NutritionTooltipNotifierPayload;
import net.sandek.network.payload.s2c.*;
import net.sandek.screen.TickedCraftingScreenHandler;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractInventoryScreen<PlayerScreenHandler> implements RecipeBookProvider {
    @Unique
    private PlayerStatsOverlay statsOverlay;
    @Unique
    private TexturedButtonWidget recipeBookWidget;
    @Unique
    private long screenTicks = 0;
    @Unique
    private int craftingTicks = 0;
    @Unique
    private int totalCraftingTicks = 0;
    @Unique
    private boolean craftingFlag;
    @Unique
    private int currentRecipeLevel;
    @Unique
    private boolean paused = false;
    @Unique
    PlayerEntity sandek$player;
    @Unique
    SandekNutritionManager nutritionManager;

    public InventoryScreenMixin(PlayerScreenHandler screenHandler, PlayerInventory playerInventory, Text text) {
        super(screenHandler, playerInventory, text);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sandek$initOther(PlayerEntity player, CallbackInfo ci) {
        this.sandek$player = player;
        this.nutritionManager = ((PlayerDataAccessor) player).getNutritionManager();
    }

    @ModifyArg(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/InventoryScreen;addDrawableChild(Lnet/minecraft/client/gui/Element;)Lnet/minecraft/client/gui/Element;"))
    private Element sandek$hook(Element par1) {
        recipeBookWidget = (TexturedButtonWidget) par1;
        return par1;
    }

    @Inject(method = "init", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/screen/ingame/InventoryScreen;narrow:Z"))
    private void sandekinitPackets(CallbackInfo ci) {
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

        statsOverlay = addDrawable(new PlayerStatsOverlay(this.client));
        statsOverlay.init(this.width, this.height, 0, 0, 80, 90);
    }

    @Inject(method = "handledScreenTick", at = @At(value = "HEAD"))
    private void sandek$tickClientSideCrafting(CallbackInfo ci) {
        screenTicks++;

        conf:
        if (craftingFlag) {
            if (paused) break conf;

            craftingTicks++;
            if (craftingTicks > totalCraftingTicks) {
                craftingTicks = 0;
            }
        } else craftingTicks = 0;
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void sandek$drawProgressData(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (craftingFlag && isPointWithinBounds(this.x + 135, this.y + 29, 16, 13, this.x + mouseX, this.y + mouseY)) {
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

        if (isPointWithinBounds(this.x + 26, this.y + 8, 49, 70, this.x + mouseX, this.y + mouseY)) {
            ClientPlayNetworking.send(new NutritionTooltipNotifierPayload(true));

            List<Text> tooltip = List.of(
                    Text.translatable("gui.sandek.tooltip.nutrition.head").withColor(0x4CE475),
                    Text.translatable("gui.sandek.tooltip.nutrition.water", Text.literal(String.format("%.1f", nutritionManager.getWater())).withColor(0xE1944B), Text.literal(String.format("%.1f", SandekNutritionManager.MAX_WATER)).withColor(0x7C6D5F)),
                    Text.translatable("gui.sandek.tooltip.nutrition.vitamin", Text.literal(String.valueOf(nutritionManager.getVitamin())).withColor(0xE1944B), Text.literal(String.valueOf(SandekNutritionManager.MAX_VITAMIN)).withColor(0x7C6D5F)),
                    Text.translatable("gui.sandek.tooltip.nutrition.cellulose", Text.literal(String.valueOf(nutritionManager.getCellulose())).withColor(0xE1944B), Text.literal(String.valueOf(SandekNutritionManager.MAX_CELLULOSE)).withColor(0x7C6D5F)),
                    Text.translatable("gui.sandek.tooltip.nutrition.protein", Text.literal(String.valueOf(nutritionManager.getProtein())).withColor(0xE1944B), Text.literal(String.valueOf(SandekNutritionManager.MAX_PROTEIN)).withColor(0x7C6D5F)),
                    Text.translatable("gui.sandek.tooltip.nutrition.glycemia", Text.literal(String.format("%.1f", nutritionManager.getGlycemia())).withColor(0xE1944B), Text.literal(String.format("%.1f", SandekNutritionManager.MAX_GLYCEMIA)).withColor(0x7C6D5F))
            );
            context.drawTooltip(this.textRenderer, tooltip, mouseX, mouseY);
        }
    }

    @Inject(method = "drawBackground", at = @At(value = "TAIL"))
    private void agrocraft$drawProgressIndicator(DrawContext context, float delta, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.client.interactionManager.hasCreativeInventory()) return;

        if (totalCraftingTicks == 0) return;
        int progress = MathHelper.floor(craftingTicks * 16f / (totalCraftingTicks + 1));

        context.drawGuiTexture(TickedCraftingScreen.PLAYER_PROGRESS_INDICATOR, 16, 14, 0, 0, this.x + 135, this.y + 29, progress, 14);
    }

    @Inject(method = "keyPressed", at = @At(value = "HEAD"), cancellable = true)
    private void sandek$listenKeys(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (keyCode == GLFW.GLFW_KEY_TAB && this.recipeBookWidget != null) {
            recipeBookWidget.playDownSound(client.getSoundManager());
            recipeBookWidget.onPress();
            cir.setReturnValue(true);
            return;
        }

//        if (keyCode == GLFW.GLFW_KEY_ESCAPE && statsOverlay.canShow) {
//            statsOverlay.canShow = false;
//            cir.setReturnValue(true);
//        }
    }

//    @Inject(method = "mouseClicked", at = @At("HEAD"))
//    private void sandek$clickPlayer(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
//        if (!this.client.interactionManager.hasCreativeInventory()
//                && button == GLFW.GLFW_MOUSE_BUTTON_LEFT
//                && isPointWithinBounds(this.x + 26, this.y + 8, 49, 70, this.x + mouseX, this.y + mouseY)) {
//            statsOverlay.open();
//        }
//    }

    @Override
    protected List<Text> getTooltipFromItem(ItemStack stack) {
        List<Text> tooltip = super.getTooltipFromItem(stack);
        if (handler.getCursorStack().isEmpty() && this.focusedSlot != null && this.focusedSlot.hasStack() && this.focusedSlot.getIndex() == 0) {
            if (currentRecipeLevel != -1 && currentRecipeLevel > 0) tooltip.add(TickedCraftingScreenHandler.CRAFTING_TABLE_REQUIRY_HINT);
        }
        return tooltip;
    }

    @Override
    public void close() {
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingRecipeUpdatePayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingPausedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingInterruptedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingStartedPayload.PAYLOAD_ID);
        ClientPlayNetworking.unregisterGlobalReceiver(CraftingFinishedPayload.PAYLOAD_ID);

        craftingFlag = false;
        craftingTicks = 0;
        currentRecipeLevel = -1;
        totalCraftingTicks = 0;
        super.close();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
