package com.brunomnsilva.adt.queue;

/**
 * Array-based {@link Queue} implementation.
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueArrayList<E> implements Queue<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public QueueArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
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
        for (int i = size - 1; i >= 0; i--) {
            result.append(elements[i]);
            if (i > 0) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }
}
