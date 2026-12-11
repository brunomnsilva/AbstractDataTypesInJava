package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;

import java.util.Arrays;

/**
 * Array-based {@link Map} implementation.
 *
 * <p>Entries are stored in a single array. Looking up a key scans the used
 * range and compares keys with {@link Object#equals}, so {@code put},
 * {@code get}, {@code remove} and {@code containsKey} are O(n). {@code keys()}
 * and {@code values()} return the entries in insertion order.</p>
 *
 * <p>The array starts with capacity 100 and doubles when full. After a
 * removal, if the array is at most 25% occupied, its capacity is halved, but
 * never below the initial capacity. {@code clear()} nulls the used slots so
 * that removed entries can be garbage-collected, then shrinks the array back
 * to the initial capacity. Space usage is O(n); the array may retain unused
 * slots.</p>
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public class MapArrayList<K, V> implements Map<K, V> {

    private static final int INITIAL_CAPACITY = 100;

    private Entry<K, V>[] entries;
    private int size;

    /**
     * Creates an empty map with the initial capacity of 100.
     */
    @SuppressWarnings("unchecked")
    public MapArrayList() {
        entries = (Entry<K, V>[])new Entry<?, ?>[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public V put(K key, V value) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");
        if(value == null) throw new IllegalArgumentException("This map does not accept null values.");

        int index = indexOf(key);
        if(index >= 0) {
            V previous = entries[index].value;
            entries[index].value = value;
            return previous;
        }

        ensureCapacity();

        entries[size] = new Entry<>(key, value);
        size++;
        return null;
    }

    @Override
    public V get(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        int index = indexOf(key);
        return index >= 0 ? entries[index].value : null;
    }

    @Override
    public V remove(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        int index = indexOf(key);
        if(index < 0) return null;

        V value = entries[index].value;
        // Close the gap by shifting the following entries to the left.
        for (int i = index; i < size - 1; i++) {
            entries[i] = entries[i + 1];
        }
        entries[size - 1] = null;
        size--;
        shrink();
        return value;
    }

    @Override
    public boolean containsKey(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        return indexOf(key) >= 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        Arrays.fill(entries, 0, size, null);
        size = 0;
        if(entries.length > INITIAL_CAPACITY) {
            entries = Arrays.copyOf(entries, INITIAL_CAPACITY);
        }
    }

    @Override
    public List<K> keys() {
        List<K> result = new ListArrayList<>();
        for (int i = 0; i < size; i++) {
            result.add(entries[i].key);
        }
        return result;
    }

    @Override
    public List<V> values() {
        List<V> result = new ListArrayList<>();
        for (int i = 0; i < size; i++) {
            result.add(entries[i].value);
        }
        return result;
    }

    /**
     * Returns the canonical representation described by {@link Map}: mappings
     * in insertion order, for example {@code {1=one, 2=two}}; an empty map is
     * represented as {@code {}}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("{");
        for (int i = 0; i < size; i++) {
            result.append(entries[i].key).append("=").append(entries[i].value);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("}").toString();
    }

    /**
     * Returns the position of a key in the used range, or -1 if it is absent.
     * Keys are never {@code null}.
     */
    private int indexOf(K key) {
        for (int i = 0; i < size; i++) {
            if(entries[i].key.equals(key)) {
                return i;
            }
        }
        return -1;
    }

    private void ensureCapacity() {
        if(size >= entries.length) {
            entries = Arrays.copyOf(entries, entries.length * 2);
        }
    }

    /**
     * Halves the capacity when the array is at most 25% occupied, never
     * going below the initial capacity.
     */
    private void shrink() {
        if(entries.length > INITIAL_CAPACITY && size <= entries.length / 4) {
            entries = Arrays.copyOf(entries, Math.max(INITIAL_CAPACITY, entries.length / 2));
        }
    }

    /**
     * A key-value pair stored in the array.
     *
     * <p>The key is final because it identifies the entry and never changes;
     * only the value is replaced when the same key is put again.</p>
     */
    private static final class Entry<K, V> {
        private final K key;
        private V value;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
