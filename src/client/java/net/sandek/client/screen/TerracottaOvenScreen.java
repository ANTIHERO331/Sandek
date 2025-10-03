package net.sandek.client.screen;

import net.minecraft.client.gui.screen.recipebook.FurnaceRecipeBookScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;
import net.sandek.screen.TerracottaOvenScreenHandler;

public class TerracottaOvenScreen extends AbstractLeveledFurnaceScreen<TerracottaOvenScreenHandler> {
    private static final Identifier LIT_PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/lit_progress");
    private static final Identifier BURN_PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/burn_progress");
    private static final Identifier TEXTURE = Identifier.of(Sandek.ID, "textures/gui/container/terracotta_oven.png");

    public TerracottaOvenScreen(TerracottaOvenScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, new FurnaceRecipeBookScreen(), inventory, title, TEXTURE, LIT_PROGRESS_TEXTURE, BURN_PROGRESS_TEXTURE);
    }
}
