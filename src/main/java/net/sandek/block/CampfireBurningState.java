package net.sandek.block;

import net.minecraft.util.StringIdentifiable;

public enum CampfireBurningState implements StringIdentifiable {
    SIGNAL_FIRE("signal_fire"),
    FIRE("fire"),
    FLAME("flame"),
    EMBER("ember"),
    CINDER("cinder");

    private final String name;

    CampfireBurningState(String name) {
        this.name = name;
    }

    @Override
    public String asString() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
