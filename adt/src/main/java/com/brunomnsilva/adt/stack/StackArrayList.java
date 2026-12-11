package com.brunomnsilva.adt.stack;

/**
 * Array-based {@link Stack} implementation.
 *
 * @param <E> the type of elements stored in the stack
 */
public class StackArrayList<E> implements Stack<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public StackArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void push(E element) {
        throw new UnsupportedOperationException("TODO: implement push");
    }

    @Override
    public E pop() {
        throw new UnsupportedOperationException("TODO: implement pop");
    }

    @Override
    public E peek() {
        throw new UnsupportedOperationException("TODO: implement peek");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: implement size");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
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
}
