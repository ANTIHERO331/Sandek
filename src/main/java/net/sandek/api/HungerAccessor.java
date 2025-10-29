package net.sandek.api;

public interface HungerAccessor {
    int getMaxFoodValue();

    void setMaxFoodValue(int maxHunger);

    int getHealTickTimer();

    void setHealTickTimer(int value);

    float getMaxExhaustion();

    void setMaxExhaustion(float value);
}
