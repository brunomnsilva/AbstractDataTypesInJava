package com.brunomnsilva.adt.stack;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Array-based {@link Stack} implementation.
 *
 * <p>Elements are stored in a resizable array whose initial capacity is 100.
 * The array doubles when full and, after a pop, halves when at most 25%
 * occupied, but never below the initial capacity. This keeps pushes and pops
 * amortized constant time.</p>
 *
 * <p>{@code clear()} nulls the used slots so that removed elements can be
 * garbage-collected, then shrinks the array back to the initial capacity.
 * Space usage is O(n); the array may retain unused slots.</p>
 *
 * @param <E> the type of elements stored in the stack
 */
public class StackArrayList<E> implements Stack<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    /**
     * Creates an empty stack with the initial capacity of 100.
     */
    @SuppressWarnings("unchecked")
    public StackArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void push(E element) {
        if(element == null) throw new IllegalArgumentException("This stack does not accept null elements.");

        ensureCapacity();

        elements[size++] = element;
    }

    @Override
    public E pop() {
        if(isEmpty()) throw new NoSuchElementException("The stack is empty.");

        E element = elements[size - 1];
        elements[size - 1] = null;
        size--;
        shrink();
        return element;
    }

    @Override
    public E peek() {
        if(isEmpty()) throw new NoSuchElementException("The stack is empty.");

        return elements[size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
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
     * Returns the canonical representation described by {@link Stack}: elements
     * from top to bottom, for example {@code [3, 2, 1]}; an empty stack is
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
