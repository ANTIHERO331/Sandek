package net.sandek.api;

import org.apache.commons.compress.utils.Lists;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class ListIterator<T> {
    List<ElementVisitable<T>> list = Lists.newArrayList();
    private int iteratTick = 0;
    private Consumer<T> function = t -> {};
    public boolean finished = false;

    public static <T> ListIterator<T> create(Consumer<T> function) {
        var iterator = new ListIterator<T>();
        iterator.function = function;
        return iterator;
    }

    public static <T> ListIterator<T> create(List<T> list, Consumer<T> function) {
        var iterator = create(function);
        iterator.list.addAll(list.stream().map(ElementVisitable::new).toList());
        return iterator;
    }

    public void tick() {
        if (iteratTick < list.size() && !finished) {
            var ele = list.get(iteratTick);
            function.accept(ele.value);
            ele.markVisited();
            iteratTick++;
        }

        if (iteratTick > list.size()) {
            iteratTick = 0;
            finished = true;
        }
    }

    public void add(T t) {
        list.add(new ElementVisitable<>(t));
    }

    public void addAll(Collection<T> c) {
        list.addAll(c.stream().map(ElementVisitable::new).toList());
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public boolean isFinished() {
        return finished;
    }

    public int getStage() {
        return iteratTick;
    }

    public void clearVisited() {
        list.removeIf(e -> e.visited);
    }

    public void clear() {
        list.clear();
    }

    static class ElementVisitable<E> {
        final E value;
        boolean visited = false;

        ElementVisitable(E e) {value = e;}

        void markVisited() {visited = true;}
    }
}
