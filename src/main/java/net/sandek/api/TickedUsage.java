package net.sandek.api;

public interface TickedUsage {
    void sandek$resetLastUsedTicks();

    int sandek$getLastUsedTicks();

    void sandek$setLastUsedTicks(int value);

    void sandek$addLastUsedTicks();
}
