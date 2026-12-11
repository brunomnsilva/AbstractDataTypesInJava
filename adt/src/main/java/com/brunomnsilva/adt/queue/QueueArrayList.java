package com.brunomnsilva.adt.queue;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Array-based {@link Queue} implementation.
 *
 * <p>Elements are enqueued at the head of the array and dequeued from its
 * tail. Enqueueing therefore shifts all existing elements one position to
 * the right, making it O(n); dequeueing is O(1) amortized and inspecting the
 * front is O(1).</p>
 *
 * <p>The array starts with capacity 100 and doubles when full. After a
 * dequeue, if the array is at most 25% occupied, its capacity is halved, but
 * never below the initial capacity. {@code clear()} nulls the used slots so
 * that removed elements can be garbage-collected, then shrinks the array back
 * to the initial capacity. Space usage is O(n); the array may retain unused
 * slots.</p>
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueArrayList<E> implements Queue<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    /**
     * Creates an empty queue with the initial capacity of 100.
     */
    @SuppressWarnings("unchecked")
    public QueueArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void enqueue(E element) {
        if(element == null) throw new IllegalArgumentException("This queue does not accept null elements.");

        ensureCapacity();

        // Make room at index 0, shifting the existing elements to the right.
        for (int i = size; i > 0; i--) {
            elements[i] = elements[i - 1];
        }
        elements[0] = element;
        size++;
    }

    @Override
    public E dequeue() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        E element = elements[size - 1];
        elements[size - 1] = null;
        size--;
        shrink();
        return element;
    }

    @Override
    public E front() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        return elements[size - 1];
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
        Arrays.fill(elements, 0, size, null);
        size = 0;
        if(elements.length > INITIAL_CAPACITY) {
            elements = Arrays.copyOf(elements, INITIAL_CAPACITY);
        }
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

    private void ensureCapacity() {
        if(size >= elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    /**
     * Halves the capacity when the array is at most 25% occupied, never
     * going below the initial capacity.
     */
    private void shrink() {
        if(elements.length > INITIAL_CAPACITY && size <= elements.length / 4) {
            elements = Arrays.copyOf(elements, Math.max(INITIAL_CAPACITY, elements.length / 2));
        }
    }
}
