package net.sandek.client.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class PlayerStatsOverlay implements Drawable, Element, Selectable {
    public static final Identifier HOTBAR_TEXTURE = Identifier.ofVanilla("hud/hotbar");
    public static final Identifier HOTBAR_SELECTION_TEXTURE = Identifier.ofVanilla("hud/hotbar_selection");
    public static final Identifier CELLULOSE = Identifier.ofVanilla("stats_icon/cellulose_food");
    public static final Identifier PROTEIN = Identifier.ofVanilla("stats_icon/protein_food");
    public static final Identifier SUGAR = Identifier.ofVanilla("stats_icon/sugar_food");
    public static final Identifier VITAMIN = Identifier.ofVanilla("stats_icon/vitamin_food");
    public static final Identifier WATER = Identifier.ofVanilla("stats_icon/water_food");
    private final MinecraftClient client;
    public boolean canShow = false;
    PlayerEntity player;
    int ovelayX;
    int overlayY;
    int width = -1;
    int height = -1;
    private StatsEntry currentStatEntry = StatsEntry.HEALTH;
    private int screenWidth;
    private int screenHeight;

    public PlayerStatsOverlay(MinecraftClient client) {
        this.client = client;
    }

    public void init(int screenWidth, int screenHeight, int ovelayX, int overlayY, int width, int height) {
        this.player = client.player;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.ovelayX = ovelayX;
        this.overlayY = overlayY;
        this.width = width;
        this.height = height;
    }

    public void open() {
        canShow = true;
    }

    public void close() {
        canShow = false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        RenderSystem.disableDepthTest();
        if (canShow) {
            this.client.gameRenderer.renderBlur(delta);

            context.getMatrices().push();
            context.getMatrices().translate(0, 0, 800);
//            context.enableScissor(ovelayX, overlayY, width, height);

            context.fill(ovelayX, overlayY, ovelayX + width, overlayY + height, 0xFFFFFFFF);
            InventoryScreen.drawEntity(context, 26, 8, 75, 78, 30, 0.0625F, mouseX, mouseY, player);
            context.drawGuiTexture(HOTBAR_TEXTURE, 30, 30, 39, 39);

//            context.disableScissor();
            context.getMatrices().pop();
        }
        RenderSystem.enableDepthTest();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        currentStatEntry = StatsEntry.getNext(currentStatEntry);

        return Element.super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return Element.super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_E) {
            this.close();
        }
        return Element.super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isFocused() {
        return false;
    }

    @Override
    public void setFocused(boolean focused) {

    }

    @Override
    public SelectionType getType() {
        return null;
    }

    @Override
    public void appendNarrations(NarrationMessageBuilder builder) {

    }

    public enum StatsEntry {
        HEALTH("health"),
        HUNGER("hunger"),
        SATURATION("saturation"),
        EXHAUSTION("exhaustion"),
        WATER("water"),
        VITAMIN("vitamin"),
        CELLULOSE("cellulose"),
        PROTEIN("protein"),
        GLYCEMIA("glycemia");

        private final String id;

        StatsEntry(String id) {
            this.id = id;
        }

        public static StatsEntry getNext(StatsEntry current) {
            List<StatsEntry> entries = List.of(StatsEntry.class.getEnumConstants());
            for (int i = 0; i < entries.size(); i++) {
                if (entries.get(i).toString().equals(current.toString())) {
                    int nextIndex = i + 1;
                    if (nextIndex >= entries.size()) {
                        return entries.getFirst();
                    } else return entries.get(nextIndex);
                }
            }
            return current;
        }

        public static StatsEntry getPrevious(StatsEntry current) {
            List<StatsEntry> entries = List.of(StatsEntry.class.getEnumConstants());
            for (int i = 0; i < entries.size(); i++) {
                if (entries.get(i).toString().equals(current.toString())) {
                    int nextIndex = i - 1;
                    if (nextIndex < 0) {
                        return entries.getLast();
                    } else return entries.get(nextIndex);
                }
            }
            return current;
        }

        @Override
        public String toString() {
            return id;
        }
    }
}
