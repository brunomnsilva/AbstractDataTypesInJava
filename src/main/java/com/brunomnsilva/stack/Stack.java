package com.brunomnsilva.stack;

import java.util.NoSuchElementException;

/**
 * A Last-In-First-Out (LIFO) abstract data type.
 *
 * @param <E> the type of elements stored in the stack
 */
public interface Stack<E> {

    /**
     * Inserts an element at the top of the stack.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if element is not allowed in this stack, e.g., is null or duplicate.
     */
    void push(E element);

    /**
     * Removes and returns the element at the top of the stack.
     *
     * @return the element at the top of the stack
     * @throws NoSuchElementException if the stack is empty
     */
    E pop();

    /**
     * Returns the element at the top of the stack without removing it.
     *
     * @return the element at the top of the stack
     * @throws NoSuchElementException if the stack is empty
     */
    E peek();

    /**
     * Returns the number of elements in the stack.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Checks whether the stack is empty.
     *
     * @return true if the stack is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Clears the contents of the stack, returning to empty state.
     */
    void clear();
}

