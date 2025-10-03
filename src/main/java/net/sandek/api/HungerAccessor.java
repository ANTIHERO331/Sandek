package net.sandek.api;

public interface HungerAccessor {
    String MAX_HUNGER_KEY = "MaxFoodLevel";

    int getMaxHunger();

    int getHealTickTimer();

    void setHealTickTimer(int value);
}
