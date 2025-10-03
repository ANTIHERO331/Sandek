package net.sandek.mixin.component.type;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.sandek.component.type.SandekFoodComponents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodComponents.class)
public abstract class FoodComponentsMixin {
    @Mutable
    @Shadow @Final public static FoodComponent APPLE;
    @Mutable
    @Shadow @Final public static FoodComponent BAKED_POTATO;
    @Mutable
    @Shadow @Final public static FoodComponent BEEF;
    @Mutable
    @Shadow @Final public static FoodComponent BEETROOT;
    @Mutable
    @Shadow @Final public static FoodComponent BEETROOT_SOUP;
    @Mutable
    @Shadow @Final public static FoodComponent BREAD;
    @Mutable
    @Shadow @Final public static FoodComponent CARROT;
    @Mutable
    @Shadow @Final public static FoodComponent CHICKEN;
    @Mutable
    @Shadow @Final public static FoodComponent CHORUS_FRUIT;
    @Mutable
    @Shadow @Final public static FoodComponent COD;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_BEEF;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_CHICKEN;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_COD;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_MUTTON;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_PORKCHOP;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_RABBIT;
    @Mutable
    @Shadow @Final public static FoodComponent COOKED_SALMON;
    @Mutable
    @Shadow @Final public static FoodComponent COOKIE;
    @Mutable
    @Shadow @Final public static FoodComponent DRIED_KELP;
    @Mutable
    @Shadow @Final public static FoodComponent ENCHANTED_GOLDEN_APPLE;
    @Mutable
    @Shadow @Final public static FoodComponent GOLDEN_APPLE;
    @Mutable
    @Shadow @Final public static FoodComponent GOLDEN_CARROT;
    @Mutable
    @Shadow @Final public static FoodComponent HONEY_BOTTLE;
    @Mutable
    @Shadow @Final public static FoodComponent MELON_SLICE;
    @Mutable
    @Shadow @Final public static FoodComponent MUSHROOM_STEW;
    @Mutable
    @Shadow @Final public static FoodComponent MUTTON;
    @Mutable
    @Shadow @Final public static FoodComponent POISONOUS_POTATO;
    @Mutable
    @Shadow @Final public static FoodComponent PORKCHOP;
    @Mutable
    @Shadow @Final public static FoodComponent PUFFERFISH;
    @Mutable
    @Shadow @Final public static FoodComponent PUMPKIN_PIE;
    @Mutable
    @Shadow @Final public static FoodComponent RABBIT;
    @Mutable
    @Shadow @Final public static FoodComponent RABBIT_STEW;
    @Mutable
    @Shadow @Final public static FoodComponent ROTTEN_FLESH;
    @Mutable
    @Shadow @Final public static FoodComponent SALMON;
    @Mutable
    @Shadow @Final public static FoodComponent SPIDER_EYE;
    @Mutable
    @Shadow @Final public static FoodComponent SUSPICIOUS_STEW;
    @Mutable
    @Shadow @Final public static FoodComponent SWEET_BERRIES;
    @Mutable
    @Shadow @Final public static FoodComponent GLOW_BERRIES;
    @Mutable
    @Shadow @Final public static FoodComponent OMINOUS_BOTTLE;


    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void sandek$setFoodComponents(CallbackInfo ci) {
        /*
         * Modifier calc formula: modifier = trueSaturation / (food * 2)
         * if food = 0, then: modifier = trueSaturation / 2
         */
        APPLE = SandekFoodComponents.builder(1, 2f).build();
        BAKED_POTATO = SandekFoodComponents.builder(6, 5f).build();
        BEEF = SandekFoodComponents.builder(5, 5F).build();
        BEETROOT = SandekFoodComponents.builder(1, 2f).build();
        BEETROOT_SOUP = SandekFoodComponents.builder(6, 12f).build();
        BREAD = SandekFoodComponents.builder(2, 8F).build();
        CARROT = SandekFoodComponents.builder(2, 2f).build();
        CHICKEN = SandekFoodComponents.builder(3, 3F)
                .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 600, 0), 0.3F)
                .build();
        CHORUS_FRUIT = SandekFoodComponents.builder(1, 2f).alwaysEdible().build();
        COD = SandekFoodComponents.builder(3, 3f).build();
        COOKED_BEEF = SandekFoodComponents.builder(10, 10f).build();
        COOKED_CHICKEN = SandekFoodComponents.builder(6, 6F).build();
        COOKED_COD = SandekFoodComponents.builder(6, 6F).build();
        COOKED_MUTTON = SandekFoodComponents.builder(6, 6F).build();
        COOKED_PORKCHOP = SandekFoodComponents.builder(8, 8F).build();
        COOKED_RABBIT = SandekFoodComponents.builder(6, 6F).build();
        COOKED_SALMON = SandekFoodComponents.builder(4, 4F).build();
        COOKIE = SandekFoodComponents.builder(1, 3F).build();
        DRIED_KELP = SandekFoodComponents.builder(1, 2F).snack().build();
        ENCHANTED_GOLDEN_APPLE = SandekFoodComponents.builder(1, 10f)
                .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 400, 1), 1.0F)
                .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 6000, 0), 1.0F)
                .statusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 6000, 0), 1.0F)
                .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 3), 1.0F)
                .alwaysEdible()
                .build();
        GOLDEN_APPLE = SandekFoodComponents.builder(1, 10f)
                .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1), 1.0F)
                .statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 0), 1.0F)
                .alwaysEdible()
                .build();
        GOLDEN_CARROT = SandekFoodComponents.builder(4, 10f).build();
        HONEY_BOTTLE = SandekFoodComponents.builder(4, 1F).build();
        MELON_SLICE = SandekFoodComponents.builder(1, 1f).build();
        MUSHROOM_STEW = SandekFoodComponents.builder(2, 4f).usingConvertsTo(Items.BOWL).build();
        MUTTON = SandekFoodComponents.builder(3, 3F).build();
        POISONOUS_POTATO = SandekFoodComponents.builder(2, 0)
                .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0), 0.8f)
                .build();
        PORKCHOP = SandekFoodComponents.builder(4, 4F).build();
        PUFFERFISH = SandekFoodComponents.builder(1, 1F)
                .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 3600, 2), 1.0F)
                .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 0), 1.0F)
                .build();
        PUMPKIN_PIE = SandekFoodComponents.builder(6, 10F).build();
        RABBIT = SandekFoodComponents.builder(3, 3F).build();
        RABBIT_STEW = SandekFoodComponents.builder(16, 16f).usingConvertsTo(Items.BOWL).build();
        ROTTEN_FLESH = SandekFoodComponents.builder(1, 2F)
                .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 3000, 0), 0.8F)
                .build();
        SALMON = SandekFoodComponents.builder(2, 2F).build();
        SPIDER_EYE = SandekFoodComponents.builder(0, 1F)
                .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 3000, 1), 1.0F)
                .build();
        SUSPICIOUS_STEW = SandekFoodComponents.builder(4, 6f).usingConvertsTo(Items.BOWL).alwaysEdible().build();
        SWEET_BERRIES = SandekFoodComponents.builder(1, 1F).build();
        GLOW_BERRIES = SandekFoodComponents.builder(1, 3F).build();
        OMINOUS_BOTTLE = SandekFoodComponents.builder(0, 1F).build();
    }
}
