package com.brunomnsilva.adt.queue;

/**
 * Circular array-based {@link Queue} implementation.
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueCircularArray<E> implements Queue<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int head;
    private int tail;
    private int size;

    @SuppressWarnings("unchecked")
    public QueueCircularArray() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        head = 0;
        tail = 0;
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
        for (int i = 0; i < size; i++) {
            result.append(elements[(head + i) % elements.length]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }
}
