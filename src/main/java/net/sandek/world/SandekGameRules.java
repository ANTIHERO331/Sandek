package net.sandek.world;

import net.minecraft.world.GameRules;

public class SandekGameRules {
    public static final GameRules.Key<GameRules.IntRule> ITEM_USE_COOLDOWN = GameRules.register("item_use_cooldown", GameRules.Category.PLAYER, GameRules.IntRule.create(4));
    public static final GameRules.Key<GameRules.IntRule> CONSUMING_COOLDOWN = GameRules.register("consuming_cooldown", GameRules.Category.PLAYER, GameRules.IntRule.create(20));
    public static final GameRules.Key<GameRules.IntRule> HOSTILE_STUCK_TICK = GameRules.register("hostile_stuck_tick", GameRules.Category.MOBS, GameRules.IntRule.create(60));

    public static void init() {}
}
