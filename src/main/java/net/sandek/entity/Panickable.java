package net.sandek.entity;

public interface Panickable {
    boolean getPanicFlag();

    void setPanicking(boolean value);

    int getMaxPanickingTicks();

    void setMaxPanickingTicks(int maxPanickingTicks);
}
