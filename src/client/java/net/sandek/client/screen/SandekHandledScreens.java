package net.sandek.client.screen;

import net.sandek.screen.SandekScreenHandlerTypes;

import static net.minecraft.client.gui.screen.ingame.HandledScreens.register;

public class SandekHandledScreens {
    public static void init() {}

    static {
        register(SandekScreenHandlerTypes.TICKED_CRAFTING, TickedCraftingScreen::new);
        register(SandekScreenHandlerTypes.OVEN, OvenScreen::new);
        register(SandekScreenHandlerTypes.TERRACOTTA_OVEN, TerracottaOvenScreen::new);
        register(SandekScreenHandlerTypes.FURNACE, FurnaceScreen::new);
        register(SandekScreenHandlerTypes.BLASTER, BlastingScreen::new);
        register(SandekScreenHandlerTypes.SMOKER, SmokerScreen::new);
    }
}
