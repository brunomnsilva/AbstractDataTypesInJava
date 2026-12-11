package com.brunomnsilva.adt.queue;

/**
 * Doubly-linked {@link Queue} implementation with header and trailer sentinels.
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueLinkedList<E> implements Queue<E> {

    private final Node<E> header;
    private final Node<E> trailer;
    private int size;

    public QueueLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, null, null);
        header.next = trailer;
        trailer.prev = header;
        size = 0;
    }

    @Override
    public void enqueue(E element) {
        throw new UnsupportedOperationException("TODO: implement enqueue");
    }

    @Override
    public E dequeue() {
        throw new UnsupportedOperationException("TODO: implement dequeue");
    }

    @Override
    public E front() {
        throw new UnsupportedOperationException("TODO: implement front");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: implement size");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
    }

    /**
     * Returns the canonical representation described by {@link Queue}: elements
     * from front to rear, for example {@code [1, 2, 3]}; an empty queue is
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
        private final E element;
        private Node<E> prev;
        private Node<E> next;

        Node(E element, Node<E> prev, Node<E> next) {
            this.element = element;
            this.prev = prev;
            this.next = next;
        }
    }
}
