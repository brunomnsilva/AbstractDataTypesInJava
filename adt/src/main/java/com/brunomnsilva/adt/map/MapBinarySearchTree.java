package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Binary-search-tree {@link Map} implementation.
 *
 * @param <K> the type of keys, which must be comparable
 * @param <V> the type of values
 */
public class MapBinarySearchTree<K extends Comparable<? super K>, V> implements Map<K, V> {

    private BSTNode<K, V> root;
    private int size;

    public MapBinarySearchTree() {
        root = null;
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
     * in ascending key order, for example {@code {1=one, 2=two}}; an empty map
     * is represented as {@code {}}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("{");
        Deque<BSTNode<K, V>> stack = new ArrayDeque<>();
        BSTNode<K, V> current = this.root;
        boolean first = true;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            if (!first) {
                result.append(", ");
            }
            result.append(current.key).append("=").append(current.value);
            first = false;
            current = current.right;
        }

        return result.append("}").toString();
    }

    private static class BSTNode<K, V> {
        private K key;
        private V value;

        private BSTNode<K, V> left;
        private BSTNode<K, V> right;

        private BSTNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
