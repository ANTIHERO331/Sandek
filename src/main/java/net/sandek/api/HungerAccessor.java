package net.sandek.api;

public interface HungerAccessor {
    int getMaxHunger();

    void setMaxHunger(int maxHunger);

    int getHealTickTimer();

    void setHealTickTimer(int value);

    void setMaxExhaustion(float value);
}
