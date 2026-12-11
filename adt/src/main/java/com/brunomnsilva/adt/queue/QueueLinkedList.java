package com.brunomnsilva.adt.queue;

import java.util.NoSuchElementException;

/**
 * Doubly-linked {@link Queue} implementation with header and trailer
 * sentinels.
 *
 * <p>Elements are enqueued before the trailer and dequeued after the header.
 * The sentinels remove the need for special cases when enqueueing into an
 * empty queue or dequeueing the last element. Enqueueing and dequeueing only
 * update links, so both are O(1) and no resizing is required.</p>
 *
 * <p>{@code clear()} reconnects the header to the trailer, letting the
 * garbage collector reclaim the chain. Space usage is O(n), with one node per
 * element.</p>
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueLinkedList<E> implements Queue<E> {

    private final Node<E> header;
    private final Node<E> trailer;
    private int size;

    /**
     * Creates an empty queue.
     */
    public QueueLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, null, null);
        header.next = trailer;
        trailer.prev = header;
        size = 0;
    }

    @Override
    public void enqueue(E element) {
        if(element == null) throw new IllegalArgumentException("This queue does not accept null elements.");

        Node<E> node = new Node<>(element, trailer.prev, trailer);
        trailer.prev.next = node;
        trailer.prev = node;
        size++;
    }

    @Override
    public E dequeue() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        Node<E> first = header.next;
        E element = first.element;
        header.next = first.next;
        first.next.prev = header;
        size--;
        return element;
    }

    @Override
    public E front() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        return header.next.element;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        header.next = trailer;
        trailer.prev = header;
        size = 0;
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
