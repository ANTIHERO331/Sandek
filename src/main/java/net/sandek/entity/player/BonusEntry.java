package net.sandek.entity.player;

import net.minecraft.entity.player.PlayerEntity;

import java.util.function.Consumer;
import java.util.function.Function;

public record BonusEntry<V>(Consumer<PlayerEntity> consumer, Function<V, V> function, Function<PlayerEntity, V> accessor) {
    public V access(PlayerEntity player) {
        return accessor.apply(player);
    }

    public V preview(V v) {
        return function.apply(v);
    }

    public void apply(PlayerEntity player) {
        consumer.accept(player);
    }

    public static <V> Builder<V> builder() {
        return new Builder<V>();
    }

    public static class Builder<V> {
        private Consumer<PlayerEntity> consumer = player -> {};
        private Function<V, V> function = player -> null;
        private Function<PlayerEntity, V> accessor = player -> null;

        public Builder<V> toApply(Consumer<PlayerEntity> consumer) {
            this.consumer = consumer;
            return this;
        }

        public Builder<V> toPreview(Function<V, V> function) {
            this.function = function;
            return this;
        }

        public Builder<V> toAccess(Function<PlayerEntity, V> accessor) {
            this.accessor = accessor;
            return this;
        }

        public BonusEntry<V> build() {
            return new BonusEntry<>(consumer, function, accessor);
        }
    }
}
