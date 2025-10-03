package net.sandek.main.registry;

import com.google.common.collect.Maps;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.sandek.main.Sandek;
import org.apache.commons.compress.utils.Lists;

import java.util.*;
import java.util.function.BiConsumer;

public interface SandekRegistry<K, V> {
    List<SandekRegistry<?, ?>> REGISTRIES = new ArrayList<>();

    static <K, V> SandekRegistry<K, V> of(String id) {
        return of(Identifier.of(Sandek.ID, id));
    }

    static <K, V> SandekRegistry<K, V> of(Identifier identifier) {
        SandekRegistry<K, V> registry = new SandekSimpleRegistry<>(identifier);
        REGISTRIES.add(registry);
        return registry;
    }

    static <E> SandekSimpleSingleRegistry<E> ofIndexed(String id) {
        return ofIndexed(Identifier.of(Sandek.ID, id));
    }

    static <E> SandekSimpleSingleRegistry<E> ofIndexed(Identifier identifier) {
        SandekSimpleSingleRegistry<E> registry = new SandekSimpleSingleRegistry<>(identifier);
        REGISTRIES.add(registry);
        return registry;
    }

    Map<K, V> getRegistry();

    Map.Entry<K, V> register(K key, V value);

    boolean hasKey(K key);

    boolean hasValue(V value);

    boolean hasEntry(Map.Entry<K, V> entry);

    void forEach(BiConsumer<K, V> function);

    void clear();

    V get(K key);

    V getOrDefault(K key, V defaultValue);

    V set(K key, V value);

    Identifier getId();

    String getTranslationKey();

    class SandekSimpleSingleRegistry<E> implements SandekRegistry<Integer, E> {
        final List<E> registry = Lists.newArrayList();
        private final Identifier identifier;

        public SandekSimpleSingleRegistry(Identifier identifier) {
            this.identifier = identifier;
        }

        @Override
        public Map<Integer, E> getRegistry() {
            Map<Integer, E> map = Maps.newLinkedHashMap();
            for (int i = 0; i < registry.size(); i++) {
                map.put(i, registry.get(i));
            }
            return map;
        }

        public int register(E value) {
            registry.add(value);
            return registry.indexOf(value);
        }

        @Override
        public Map.Entry<Integer, E> register(Integer key, E value) {
            registry.add(value);
            return new AbstractMap.SimpleImmutableEntry<>(key, value);
        }

        @Override
        public boolean hasKey(Integer key) {
            return key >= 0 && key < registry.size();
        }

        @Override
        public boolean hasValue(E value) {
            return registry.contains(value);
        }

        @Override
        public boolean hasEntry(Map.Entry<Integer, E> entry) {
            return hasValue(entry.getValue());
        }

        @Override
        public void forEach(BiConsumer<Integer, E> function) {
            for (int i = 0; i < registry.size(); i++) {
                function.accept(i, registry.get(i));
            }
        }

        @Override
        public void clear() {
            registry.clear();
        }

        @Override
        public E get(Integer key) {
            return registry.get(key);
        }

        @Override
        public E getOrDefault(Integer key, E defaultValue) {
            var v = registry.get(key);
            return v == null ? defaultValue : v;
        }

        @Override
        public E set(Integer key, E value) {
            return registry.set(key, value);
        }

        @Override
        public Identifier getId() {
            return identifier;
        }

        @Override
        public String getTranslationKey() {
            return Util.createTranslationKey("registry.single", getId());
        }
    }

    class SandekSimpleRegistry<K, V> implements SandekRegistry<K, V> {
        final Map<K, V> registry = Maps.newHashMap();
        private final Identifier identifier;

        public SandekSimpleRegistry(Identifier identifier) {
            this.identifier = identifier;
        }

        @Override
        public Map<K, V> getRegistry() {
            return registry;
        }

        @Override
        public Map.Entry<K, V> register(K key, V value) {
            if (registry.containsKey(key)) {
                Sandek.LOGGER.warn("Duplicate registry entry {} in registry [{}]; will override it!", key, getId());
            }
            registry.put(key, value);
            return new AbstractMap.SimpleImmutableEntry<>(key, value);
        }

        @Override
        public boolean hasKey(K key) {
            return registry.containsKey(key);
        }

        @Override
        public boolean hasValue(V value) {
            return registry.containsValue(value);
        }

        @Override
        public boolean hasEntry(Map.Entry<K, V> entry) {
            return hasKey(entry.getKey()) && hasValue(entry.getValue());
        }

        @Override
        public void forEach(BiConsumer<K, V> function) {
            for (Map.Entry<K, V> entry : registry.entrySet()) {
                function.accept(entry.getKey(), entry.getValue());
            }
        }

        @Override
        public void clear() {
            registry.clear();
        }

        @Override
        public V get(K key) {
            return registry.get(key);
        }

        @Override
        public V getOrDefault(K key, V defaultValue) {
            return registry.getOrDefault(key, defaultValue);
        }

        @Override
        public V set(K key, V value) {
            V prev = registry.get(key);
            if (Objects.equals(prev, value)) {
                return prev;
            }
            return registry.put(key, value);
        }

        @Override
        public Identifier getId() {
            return identifier;
        }

        @Override
        public String getTranslationKey() {
            return Util.createTranslationKey("registry", getId());
        }
    }
}
