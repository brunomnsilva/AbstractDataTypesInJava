package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;

import java.util.Arrays;

/**
 * Hash-table {@link Map} implementation with separate chaining.
 *
 * <p>Keys are distributed over an array of buckets using
 * {@code Math.floorMod(key.hashCode(), buckets.length)}; each bucket holds a
 * singly-linked chain of entries that hash to the same index. The table starts
 * with 16 buckets and doubles when the load factor exceeds 0.75, rehashing
 * every entry. Average {@code put}, {@code get}, {@code remove} and
 * {@code containsKey} are O(1), but degrade to O(n) when many keys collide.
 * {@code keys()} and {@code values()} return the entries in bucket order.</p>
 *
 * <p>Because lookups rely on hashing, keys must implement both
 * {@link Object#equals} and {@link Object#hashCode} consistently with each
 * other. This is a precondition; the table does not validate it.</p>
 *
 * <p>{@code clear()} resets the table to the initial 16 buckets. Space usage
 * is O(n + capacity).</p>
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public class MapHashTable<K, V> implements Map<K, V> {

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Node<K, V>[] buckets;
    private int size;

    /**
     * Creates an empty hash table with 16 buckets.
     */
    @SuppressWarnings("unchecked")
    public MapHashTable() {
        buckets = (Node<K, V>[])new Node<?, ?>[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public V put(K key, V value) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");
        if(value == null) throw new IllegalArgumentException("This map does not accept null values.");

        int index = bucketIndex(key);
        for (Node<K, V> node = buckets[index]; node != null; node = node.next) {
            if(node.key.equals(key)) {
                V previous = node.value;
                node.value = value;
                return previous;
            }
        }

        // New keys are prepended to the chain, which is constant time.
        buckets[index] = new Node<>(key, value, buckets[index]);
        size++;

        if(size > buckets.length * LOAD_FACTOR) {
            resize(buckets.length * 2);
        }
        return null;
    }

    @Override
    public V get(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        for (Node<K, V> node = buckets[bucketIndex(key)]; node != null; node = node.next) {
            if(node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    @Override
    public V remove(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        int index = bucketIndex(key);
        Node<K, V> previous = null;
        Node<K, V> current = buckets[index];
        while (current != null) {
            if(current.key.equals(key)) {
                if(previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        if(key == null) throw new IllegalArgumentException("This map does not accept null keys.");

        for (Node<K, V> node = buckets[bucketIndex(key)]; node != null; node = node.next) {
            if(node.key.equals(key)) {
                return true;
            }
        }
        return false;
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
        Arrays.fill(buckets, null);
        size = 0;
        if(buckets.length > INITIAL_CAPACITY) {
            buckets = Arrays.copyOf(buckets, INITIAL_CAPACITY);
        }
    }

    @Override
    public List<K> keys() {
        List<K> result = new ListArrayList<>();
        for (Node<K, V> bucket : buckets) {
            for (Node<K, V> node = bucket; node != null; node = node.next) {
                result.add(node.key);
            }
        }
        return result;
    }

    @Override
    public List<V> values() {
        List<V> result = new ListArrayList<>();
        for (Node<K, V> bucket : buckets) {
            for (Node<K, V> node = bucket; node != null; node = node.next) {
                result.add(node.value);
            }
        }
        return result;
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
                if(!first) {
                    result.append(", ");
                }
                result.append(node.key).append("=").append(node.value);
                first = false;
            }
        }
        return result.append("}").toString();
    }

    /**
     * Returns the bucket for a key. {@link Math#floorMod} keeps the index in
     * range even when {@code hashCode()} is negative.
     */
    private int bucketIndex(K key) {
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    /**
     * Doubles the bucket array and redistributes the existing nodes. Indices
     * must be recomputed because the modulus changed.
     */
    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        Node<K, V>[] oldBuckets = buckets;
        buckets = (Node<K, V>[])new Node<?, ?>[capacity];

        for (Node<K, V> node : oldBuckets) {
            while (node != null) {
                Node<K, V> next = node.next;
                int index = bucketIndex(node.key);
                node.next = buckets[index];
                buckets[index] = node;
                node = next;
            }
        }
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
