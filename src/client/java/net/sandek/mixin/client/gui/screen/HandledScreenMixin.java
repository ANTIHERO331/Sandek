package net.sandek.mixin.client.gui.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin  extends Screen {
    protected HandledScreenMixin(Text title) {
        super(title);
    }

//    @Inject(method = "drawMouseoverTooltip", at = @At("TAIL"))
//    private void sandek$drawFoodTooltips(DrawContext context, int x, int y, CallbackInfo ci, @Local(name = "itemStack") ItemStack stack) {
//        SandekNutritionManager.FoodNutritions foodNutritions = SandekNutritionManager.getNutritions(stack.getItem());
//        if (foodNutritions != null) {
//            List<Text> tooltip = this.getTooltipFromItem(stack);
//            foodNutritions.appendTooltip(tooltip, false);
//        }
//    }
}
