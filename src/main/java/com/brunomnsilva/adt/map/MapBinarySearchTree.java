package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;

/**
 * Binary-search-tree {@link Map} implementation.
 *
 * <p>Keys are compared with their natural ordering, so keys must be
 * {@link Comparable}. Lookups follow the tree from the root, comparing the
 * search key with each node key: O(h), where {@code h} is the tree height,
 * which degrades to O(n) when the tree is degenerate.</p>
 *
 * <p>An in-order traversal yields the keys in ascending order, which is
 * stronger than the order required by the {@link Map} contract.</p>
 *
 * @param <K> the type of keys, which must be comparable
 * @param <V> the type of values
 */
public class MapBinarySearchTree<K extends Comparable<? super K>, V> implements Map<K, V> {

    private BSTNode<K, V> root;

    public MapBinarySearchTree() {
        root = null;
    }

    @Override
    public V put(K key, V value) {
        if(key == null || value == null) throw new IllegalArgumentException("This implementation does not support null keys/values.");

        if(isEmpty()) {
            this.root = new BSTNode<>(key, value, null, null, null);
            return null;
        }

        return insertBST(key, value, this.root);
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

        //Remove the node based on the three possible scenarios
        BSTNode<K, V> parent = nodeForKey.parent;
        V removedValue = nodeForKey.value;

        //case 1: external node (no subtrees), just remove the node from the tree
        if( nodeForKey.left == null && nodeForKey.right == null ) {
            if(nodeForKey == this.root) {
                this.root = null;
            } else if( parent.left == nodeForKey ) {
                parent.left = null;
            } else { //parent.right == nodeForKey
                parent.right = null;
            }
        }
        //case 3: has both subtree; two possible methods
        //1 - replace node contents with rightmost contents of the left subtree (maximum key)
        //2 - replace node contents with leftmost contents of the right subtree (minimum key)
        //Following code uses method #2
        else if( nodeForKey.left != null && nodeForKey.right != null ) {
            BSTNode<K, V> minimumRight = getLeftmostNode(nodeForKey.right);
            //the following order is critical; remove before replacing
            remove(minimumRight.key);
            nodeForKey.key = minimumRight.key;
            nodeForKey.value = minimumRight.value;
        }
        //case 2: only has one subtree; replace node with subtree
        else {
            //which exists? left or right subtree?
            BSTNode<K, V> subTree = (nodeForKey.left != null) ? nodeForKey.left : nodeForKey.right;

            if(nodeForKey == this.root) { //it may be the root node
                this.root = subTree;
            } else {
                if( parent.left == nodeForKey ) {
                    parent.left = subTree;
                } else {
                    parent.right = subTree;
                }
            }
            subTree.parent = parent; //keep the parent link valid after the splice
        }

        return removedValue; //return previously associated value with removed key
    }

    @Override
    public boolean containsKey(K key) {
        if(key == null) throw new IllegalArgumentException("This implementation does not support null keys.");

        return searchNodeWithKey(key, this.root) != null;
    }

    @Override
    public int size() {
        return size(root);
    }

    @Override
    public boolean isEmpty() {
        return root == null;
    }

    @Override
    public void clear() {
        root = null;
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
     * Returns the mappings in ascending key order, for example
     * {@code {1=one, 2=two}}. An empty map is represented as {@code {}}.
     */
    @Override
    public String toString() {
        List<K> keys = keys();
        List<V> values = values();

        StringBuilder result = new StringBuilder("{");
        int size = keys.size();

        for (int i = 0; i < size; i++) {
            result.append(keys.get(i)).append("=").append(values.get(i));
            if (i < size - 1) {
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
                treeRoot.left = new BSTNode<>(key, value, treeRoot, null, null);
                return null; //no mapping previously existed
            }

            return insertBST(key, value, treeRoot.left); //recursive call

        } else if( comparison > 0){ //insert into right subtree

            if( treeRoot.right == null) {
                treeRoot.right = new BSTNode<>(key, value, treeRoot, null, null);
                return null; //no mapping previously existed
            }

            return insertBST(key, value, treeRoot.right); //recursive call

        } else { //key exists in current node, replace value
            V oldValue = treeRoot.value;
            treeRoot.value = value;
            return oldValue;
        }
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

    private int size(BSTNode<K, V> treeRoot) {
        if(treeRoot == null) return 0;

        return 1 + size(treeRoot.left) + size(treeRoot.right);
    }

    private static class BSTNode<K, V> {
        private K key;
        private V value;

        private BSTNode<K, V> parent;
        private BSTNode<K, V> left;
        private BSTNode<K, V> right;

        public BSTNode(K key, V value, BSTNode<K, V> parent, BSTNode<K, V> left, BSTNode<K, V> right) {
            this.key = key;
            this.value = value;
            this.parent = parent;
            this.left = left;
            this.right = right;
        }
    }
}
