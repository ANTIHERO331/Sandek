package net.sandek.block.entity;

public interface CampfireTickable {
    void addBurningTimeFromItem(int value);

    int getBurningTime();

    int getBurningTimeFromItem();

    void decreaseBurningTimeFromItem(int value);

    void addBurningTime(int value);

    void increaseBurningTime();

    void decreaseBurningTime();

    int getTicksSinceLit();

    void increaseTickSinceLit();

    void resetTicksSinceLit();
}
