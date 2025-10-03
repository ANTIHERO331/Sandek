package net.sandek.screen;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public class SandekScreenHandlerTypes {
    public static final ScreenHandlerType<TickedCraftingScreenHandler> TICKED_CRAFTING = register("ticked_crafting", TickedCraftingScreenHandler::new);
    public static final ScreenHandlerType<OvenScreenHandler> OVEN = register("oven", OvenScreenHandler::new);
    public static final ScreenHandlerType<TerracottaOvenScreenHandler> TERRACOTTA_OVEN = register("terracotta_oven", TerracottaOvenScreenHandler::new);
    public static final ScreenHandlerType<FurnaceScreenHandler> FURNACE = register("furnace", FurnaceScreenHandler::new);
    public static final ScreenHandlerType<BlastingScreenHandler> BLASTER = register("blaster", BlastingScreenHandler::new);
    public static final ScreenHandlerType<SmokerScreenHandler> SMOKER = register("smoker", SmokerScreenHandler::new);
    public static final ScreenHandlerType<DamageableAnvilScreenHandler> DAMAGEABLE_ANVIL = register("damageable_anvil", DamageableAnvilScreenHandler::new);

    public static void init() {}

    private static <T extends ScreenHandler> ScreenHandlerType<T> register(String id, ScreenHandlerType.Factory<T> factory) {
        return Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Sandek.ID, id), new ScreenHandlerType<>(factory, FeatureFlags.VANILLA_FEATURES));
    }

    private static <T extends ScreenHandler> ScreenHandlerType<T> register(String id, ScreenHandlerType.Factory<T> factory, FeatureFlag... requiredFeatures) {
        return Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Sandek.ID, id), new ScreenHandlerType<>(factory, FeatureFlags.FEATURE_MANAGER.featureSetOf(requiredFeatures)));
    }
}
