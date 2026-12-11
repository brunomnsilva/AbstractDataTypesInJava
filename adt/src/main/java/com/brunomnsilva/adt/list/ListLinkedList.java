package com.brunomnsilva.adt.list;

/**
 * Doubly-linked {@link List} implementation with header and trailer
 * sentinels.
 *
 * <p>The sentinels remove the need for special cases when inserting into an
 * empty list, appending at the end or removing the last element. Appending
 * inserts before the trailer in constant time, while any other index requires
 * walking from the header, making indexed access O(n). Once a node has been
 * located, inserting or removing it is O(1).</p>
 *
 * <p>{@code clear()} reconnects the header to the trailer, letting the
 * garbage collector reclaim the chain. Space usage is O(n), with one node per
 * element.</p>
 *
 * @param <E> the type of elements stored in the list
 */
public class ListLinkedList<E> implements List<E> {

    private final Node<E> header;
    private final Node<E> trailer;
    private int size;

    /**
     * Creates an empty list.
     */
    public ListLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, null, null);
        header.next = trailer;
        trailer.prev = header;
        size = 0;
    }

    @Override
    public void add(E element) {
        add(size, element);
    }

    @Override
    public void add(int index, E element) {
        if(element == null) throw new IllegalArgumentException("This list does not accept null elements.");
        checkPositionIndex(index);

        Node<E> successor = (index == size) ? trailer : nodeAt(index);
        Node<E> predecessor = successor.prev;
        Node<E> node = new Node<>(element, predecessor, successor);
        predecessor.next = node;
        successor.prev = node;
        size++;
    }

    @Override
    public E get(int index) {
        checkElementIndex(index);

        return nodeAt(index).element;
    }

    @Override
    public E set(int index, E element) {
        if(element == null) throw new IllegalArgumentException("This list does not accept null elements.");
        checkElementIndex(index);

        Node<E> node = nodeAt(index);
        E previous = node.element;
        node.element = element;
        return previous;
    }

    @Override
    public E remove(int index) {
        checkElementIndex(index);

        Node<E> node = nodeAt(index);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;

        // Let the removed node be garbage-collected even if the caller keeps it alive.
        node.prev = null;
        node.next = null;
        return node.element;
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
        header.next = trailer;
        trailer.prev = header;
        size = 0;
    }

    /**
     * Returns the canonical representation described by {@link List}: elements
     * from first to last, for example {@code [1, 2, 3]}; an empty list is
     * represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<E> current = header.next;
        while (current != trailer) {
            result.append(current.element);
            if (current.next != trailer) {
                result.append(", ");
            }
            current = current.next;
        }
        return result.append("]").toString();
    }

    /**
     * Returns the node at the given index. The index must refer to an
     * existing element.
     */
    private Node<E> nodeAt(int index) {
        Node<E> current = header.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    /**
     * Validates an index for an insertion, where {@code size} is a valid
     * position (append at the end).
     */
    private void checkPositionIndex(int index) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range [0, " + size + "].");
        }
    }

    /**
     * Validates an index that must refer to an existing element.
     */
    private void checkElementIndex(int index) {
        if(index < 0 || index >= size) {
            if(size == 0) {
                throw new IndexOutOfBoundsException(
                        "Index " + index + " is out of range: the list is empty.");
            }

            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range [0, " + (size - 1) + "].");
        }
    }

    private static class Node<E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;

        Node(E element, Node<E> prev, Node<E> next) {
            this.element = element;
            this.prev = prev;
            this.next = next;
        }
    }
}
