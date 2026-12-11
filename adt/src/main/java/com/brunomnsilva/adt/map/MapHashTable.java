package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;

/**
 * Hash-table {@link Map} implementation with separate chaining.
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public class MapHashTable<K, V> implements Map<K, V> {

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Node<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MapHashTable() {
        buckets = (Node<K, V>[])new Node<?, ?>[INITIAL_CAPACITY];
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
     * in bucket order, for example {@code {1=one, 2=two}}; an empty map is
     * represented as {@code {}}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("{");
        boolean first = true;
        for (Node<K, V> bucket : buckets) {
            for (Node<K, V> node = bucket; node != null; node = node.next) {
                if (!first) {
                    result.append(", ");
                }
                result.append(node.key).append("=").append(node.value);
                first = false;
            }
        }
        return result.append("}").toString();
    }

    /**
     * A key-value pair in a bucket chain.
     *
     * <p>The key is final because it identifies the entry and never changes;
     * only the value is replaced when the same key is put again.</p>
     */
    private static final class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        private Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
