package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;

/**
 * Binary-search-tree {@link Map} implementation.
 *
 * <p>Keys are compared with their natural ordering, so keys must be
 * {@link Comparable}, and {@code compareTo} must be consistent with
 * {@link Object#equals}: it must return zero exactly when the keys are equal.
 * This is a precondition; the tree does not validate it. {@code put},
 * {@code get}, {@code remove} and {@code containsKey} follow the tree from the
 * root, comparing the search key with each node key: O(h), where {@code h} is
 * the tree height, which degrades to O(n) when the tree is degenerate.</p>
 *
 * <p>An in-order traversal yields the keys in ascending order, which is
 * stronger than the order required by the {@link Map} contract. Removal copies
 * the in-order successor into a node with two children and then deletes the
 * successor from the right subtree. A {@code size} field is updated by
 * {@code put}, {@code remove} and {@code clear}, so {@code size()} is O(1).</p>
 *
 * <p>{@code clear()} simply drops the root reference. Space usage is O(n),
 * with one node per mapping.</p>
 *
 * @param <K> the type of keys, which must be comparable
 * @param <V> the type of values
 */
public class MapBinarySearchTree<K extends Comparable<? super K>, V> implements Map<K, V> {

    private BSTNode<K, V> root;
    private int size;

    /**
     * Creates an empty binary search tree.
     */
    public MapBinarySearchTree() {
        root = null;
        size = 0;
    }

    @Override
    public V put(K key, V value) {
        if(key == null || value == null) throw new IllegalArgumentException("This implementation does not support null keys/values.");

        if(this.root == null) {
            this.root = new BSTNode<>(key, value);
            size++;
            return null;
        }

        V previous = insertBST(key, value, this.root);
        if(previous == null) size++; //values are never null, so this was a new key

        return previous;
    }

    @Override
    public V get(K key) {
        if(key == null) throw new IllegalArgumentException("This implementation does not support null keys.");

        BSTNode<K, V> nodeForKey = searchNodeWithKey(key, this.root);

        return (nodeForKey == null) ? null : nodeForKey.value;
    }

    @Override
    public V remove(K key) {
        if(key == null) throw new IllegalArgumentException("This implementation does not support null keys.");

        BSTNode<K, V> nodeForKey = searchNodeWithKey(key, this.root);

        if(nodeForKey == null) return null; //mapping does not exist

        //The search above locates the value; the recursive delete below only
        //restructures the tree. This split is what allows a single size--
        //regardless of how many nodes the recursive delete has to touch.
        V removedValue = nodeForKey.value;
        this.root = removeBST(key, this.root);
        size--;

        return removedValue; //return previously associated value with removed key
    }

    @Override
    public boolean containsKey(K key) {
        if(key == null) throw new IllegalArgumentException("This implementation does not support null keys.");

        return searchNodeWithKey(key, this.root) != null;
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
        root = null;
        size = 0;
    }

    @Override
    public List<K> keys() {
        List<K> keys = new ListArrayList<>();
        appendKeys(this.root, keys);
        return keys;
    }

    @Override
    public List<V> values() {
        List<V> values = new ListArrayList<>();
        appendValues(this.root, values);
        return values;
    }

    /**
     * Returns the canonical representation described by {@link Map}: mappings
     * in ascending key order, for example {@code {1=one, 2=two}}; an empty map
     * is represented as {@code {}}.
     */
    @Override
    public String toString() {
        List<K> keys = keys();
        List<V> values = values();

        StringBuilder result = new StringBuilder("{");
        int count = keys.size();

        for (int i = 0; i < count; i++) {
            result.append(keys.get(i)).append("=").append(values.get(i));
            if (i < count - 1) {
                result.append(", ");
            }
        }
        return result.append("}").toString();
    }

    private BSTNode<K, V> searchNodeWithKey(K key, BSTNode<K, V> treeRoot) {
        if(treeRoot == null) return null;

        int comparison = key.compareTo(treeRoot.key);

        if(comparison < 0) return searchNodeWithKey(key, treeRoot.left);
        if(comparison > 0) return searchNodeWithKey(key, treeRoot.right);

        return treeRoot; // this node contains the key
    }

    private V insertBST(K key, V value, BSTNode<K, V> treeRoot) {
        if(treeRoot == null) return null;

        int comparison = key.compareTo( treeRoot.key );

        if( comparison < 0 ) { //insert into left subtree

            if( treeRoot.left == null) {
                treeRoot.left = new BSTNode<>(key, value);
                return null; //no mapping previously existed
            }

            return insertBST(key, value, treeRoot.left); //recursive call

        } else if( comparison > 0){ //insert into right subtree

            if( treeRoot.right == null) {
                treeRoot.right = new BSTNode<>(key, value);
                return null; //no mapping previously existed
            }

            return insertBST(key, value, treeRoot.right); //recursive call

        } else { //key exists in current node, replace value
            V oldValue = treeRoot.value;
            treeRoot.value = value;
            return oldValue;
        }
    }

    /**
     * Removes the mapping for {@code key} from the given subtree and returns
     * the root of the subtree that should take its place.
     *
     * <p>The mental model is: <b>every call returns the subtree that belongs
     * in the position where the call was made</b>. The caller stores that
     * result back into its own {@code left} or {@code right} field. Most calls
     * return the very same node they received, because the key lies elsewhere;
     * only the call that finds the key changes the shape of its subtree.</p>
     *
     * <p>When the key is found, the three removal cases collapse into two
     * checks. If either child is missing, the other child (possibly
     * {@code null}) takes the node's place, which covers both the leaf and the
     * one-child cases. Otherwise, the node keeps its position: the in-order
     * successor (the leftmost node of the right subtree) is copied into it,
     * and then that successor is removed from the right subtree. Because the
     * successor is leftmost, it has no left child, so its own removal ends at
     * the first check.</p>
     */
    private BSTNode<K, V> removeBST(K key, BSTNode<K, V> treeRoot) {
        if(treeRoot == null) return null;

        int comparison = key.compareTo(treeRoot.key);

        if(comparison < 0) { //key is in the left subtree
            treeRoot.left = removeBST(key, treeRoot.left);
            return treeRoot;
        }

        if(comparison > 0) { //key is in the right subtree
            treeRoot.right = removeBST(key, treeRoot.right);
            return treeRoot;
        }

        //The node was found. A missing child means the other child (possibly
        //null) takes its place, which covers both the leaf and one-child cases.
        if(treeRoot.left == null) return treeRoot.right;
        if(treeRoot.right == null) return treeRoot.left;

        //Two children: copy the in-order successor, then remove it from the
        //right subtree, where it is leftmost and therefore has no left child.
        BSTNode<K, V> successor = getLeftmostNode(treeRoot.right);
        treeRoot.key = successor.key;
        treeRoot.value = successor.value;
        treeRoot.right = removeBST(successor.key, treeRoot.right);

        return treeRoot;
    }

    private BSTNode<K, V> getLeftmostNode(BSTNode<K, V> treeRoot) {
        if(treeRoot == null) return null;

        if(treeRoot.left == null) return treeRoot;

        return getLeftmostNode(treeRoot.left);
    }

    private void appendKeys(BSTNode<K, V> treeRoot, List<K> keys) {
        if(treeRoot == null) return;

        appendKeys(treeRoot.left, keys);
        keys.add(treeRoot.key);
        appendKeys(treeRoot.right, keys);
    }

    private void appendValues(BSTNode<K, V> treeRoot, List<V> values) {
        if(treeRoot == null) return;

        appendValues(treeRoot.left, values);
        values.add(treeRoot.value);
        appendValues(treeRoot.right, values);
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
