package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;

/**
 * Array-based {@link Map} implementation.
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public class MapArrayList<K, V> implements Map<K, V> {

    private static final int INITIAL_CAPACITY = 100;

    private Entry<K, V>[] entries;
    private int size;

    @SuppressWarnings("unchecked")
    public MapArrayList() {
        entries = (Entry<K, V>[])new Entry<?, ?>[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public V put(K key, V value) {
        throw new UnsupportedOperationException("TODO: implement put");
    }

    @Override
    public V get(K key) {
        throw new UnsupportedOperationException("TODO: implement get");
    }

    @Override
    public V remove(K key) {
        throw new UnsupportedOperationException("TODO: implement remove");
    }

    @Override
    public boolean containsKey(K key) {
        throw new UnsupportedOperationException("TODO: implement containsKey");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: implement size");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
    }

    @Override
    public List<K> keys() {
        throw new UnsupportedOperationException("TODO: implement keys");
    }

    @Override
    public List<V> values() {
        throw new UnsupportedOperationException("TODO: implement values");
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
