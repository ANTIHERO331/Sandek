package net.sandek.client.screen;

import net.minecraft.client.gui.screen.recipebook.FurnaceRecipeBookScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.main.Sandek;
import net.sandek.screen.OvenScreenHandler;

import java.util.Set;
import java.util.stream.Collectors;

public class OvenScreen extends AbstractLeveledFurnaceScreen<OvenScreenHandler> {
    private static final Identifier LIT_PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/lit_progress");
    private static final Identifier BURN_PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/burn_progress");
    private static final Identifier TEXTURE = Identifier.of(Sandek.ID, "textures/gui/container/oven.png");

    public OvenScreen(OvenScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, new FurnaceRecipeBookScreen() {
            @Override
            protected Set<Item> getAllowedFuels() {
                return super.getAllowedFuels()
                        .stream()
                        .filter(item -> HeatLevels.get(item) <= 1)
                        .collect(Collectors.toSet());
            }
        }, inventory, title, TEXTURE, LIT_PROGRESS_TEXTURE, BURN_PROGRESS_TEXTURE);
    }

    @Override
    protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) {
        if (slot != null) {
            ItemStack cursorStack = handler.getCursorStack();
            if (cursorStack.getItem() instanceof BlockItem && slot.getIndex() >= 0 && slot.getIndex() < 2) return;
        }

        super.onMouseClick(slot, slotId, button, actionType);
    }
}
