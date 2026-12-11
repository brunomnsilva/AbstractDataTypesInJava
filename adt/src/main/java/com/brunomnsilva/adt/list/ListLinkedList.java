package com.brunomnsilva.adt.list;

/**
 * Doubly-linked {@link List} implementation with header and trailer sentinels.
 *
 * @param <E> the type of elements stored in the list
 */
public class ListLinkedList<E> implements List<E> {

    private final Node<E> header;
    private final Node<E> trailer;
    private int size;

    public ListLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, null, null);
        header.next = trailer;
        trailer.prev = header;
        size = 0;
    }

    @Override
    public void add(E element) {
        throw new UnsupportedOperationException("TODO: implement add(E)");
    }

    @Override
    public void add(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement add(int, E)");
    }

    @Override
    public E get(int index) {
        throw new UnsupportedOperationException("TODO: implement get");
    }

    @Override
    public E set(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement set");
    }

    @Override
    public E remove(int index) {
        throw new UnsupportedOperationException("TODO: implement remove");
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
