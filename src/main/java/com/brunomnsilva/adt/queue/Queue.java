package com.brunomnsilva.adt.queue;

import java.util.NoSuchElementException;

/**
 * A First-In-First-Out (FIFO) abstract data type.
 *
 * <p>Implementations of this contract do not accept {@code null} elements.
 * Duplicate elements are allowed.</p>
 *
 * @param <E> the type of elements stored in the queue
 */
public interface Queue<E> {

    /**
     * Inserts an element at the rear of the queue.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    void enqueue(E element);

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the element at the front of the queue
     * @throws NoSuchElementException if the queue is empty
     */
    E dequeue();

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * @return the element at the front of the queue
     * @throws NoSuchElementException if the queue is empty
     */
    E front();

    /**
     * Checks whether the queue is empty.
     *
     * @return true if the queue is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Removes all elements from the queue.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();
}
