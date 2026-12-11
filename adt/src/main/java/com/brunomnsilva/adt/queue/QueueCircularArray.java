package com.brunomnsilva.adt.queue;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Circular array-based {@link Queue} implementation.
 *
 * <p>The array is used as a ring: {@code head} identifies the front element
 * and {@code tail} identifies the next free position. Both indices wrap
 * around, so enqueueing and dequeueing are O(1) amortized. When the array is
 * resized, the elements are compacted into FIFO order starting at index 0.</p>
 *
 * <p>The array starts with capacity 100 and doubles when full. After a
 * dequeue, if the array is at most 25% occupied, its capacity is halved, but
 * never below the initial capacity. {@code clear()} resets the ring and
 * shrinks the array back to the initial capacity. Space usage is O(n); the
 * array may retain unused slots.</p>
 *
 * @param <E> the type of elements stored in the queue
 */
public class QueueCircularArray<E> implements Queue<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int head;
    private int tail;
    private int size;

    /**
     * Creates an empty queue with the initial capacity of 100.
     */
    @SuppressWarnings("unchecked")
    public QueueCircularArray() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        head = 0;
        tail = 0;
        size = 0;
    }

    @Override
    public void enqueue(E element) {
        if(element == null) throw new IllegalArgumentException("This queue does not accept null elements.");

        ensureCapacity();

        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @Override
    public E dequeue() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        E element = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        shrink();
        return element;
    }

    @Override
    public E front() {
        if(isEmpty()) throw new NoSuchElementException("The queue is empty.");

        return elements[head];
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
        Arrays.fill(elements, null);
        head = 0;
        tail = 0;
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
        for (int i = 0; i < size; i++) {
            result.append(elements[(head + i) % elements.length]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }

    private void ensureCapacity() {
        if(size >= elements.length) {
            resize(elements.length * 2);
        }
    }

    /**
     * Halves the capacity when the array is at most 25% occupied, never
     * going below the initial capacity.
     */
    private void shrink() {
        if(elements.length > INITIAL_CAPACITY && size <= elements.length / 4) {
            resize(Math.max(INITIAL_CAPACITY, elements.length / 2));
        }
    }

    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        E[] newElements = (E[])new Object[capacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
        tail = size;
    }
}
