package com.brunomnsilva.adt.stack;

import java.util.NoSuchElementException;

/**
 * A Last-In-First-Out (LIFO) abstract data type.
 *
 * <p>Implementations of this contract do not accept {@code null} elements.
 * Duplicate elements are allowed. The contract does not expose capacity or
 * internal storage.</p>
 *
 * <p><b>String representation:</b> by convention, implementations display the
 * stack from top to bottom, for example {@code [3, 2, 1]}. The leftmost
 * element is the top of the stack, which is the next element returned by
 * {@link #pop()}, and the rightmost element is the bottom. Elements are
 * separated by {@code ", "}; an empty stack is represented as {@code []}.
 * This representation is intended for visualization and debugging, not for
 * serialization or parsing, and it is not part of the behavioral contract.</p>
 *
 * @param <E> the type of elements stored in the stack
 */
public interface Stack<E> {

    /**
     * Inserts an element at the top of the stack.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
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
     * Removes all elements from the stack.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();
}

