package com.brunomnsilva.adt.list;

import java.util.Arrays;

/**
 * Array-based {@link List} implementation.
 *
 * <p>Elements are stored in contiguous positions, so indexed access is O(1).
 * Appending is O(1) amortized, but inserting or removing at an arbitrary
 * index shifts part of the array and is therefore O(n).</p>
 *
 * <p>The array starts with capacity 100 and doubles when full. After a
 * removal, if the array is at most 25% occupied, its capacity is halved, but
 * never below the initial capacity. {@code clear()} nulls the used slots so
 * that removed elements can be garbage-collected, then shrinks the array back
 * to the initial capacity. Space usage is O(n); the array may retain unused
 * slots.</p>
 *
 * @param <E> the type of elements stored in the list
 */
public class ListArrayList<E> implements List<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    /**
     * Creates an empty list with the initial capacity of 100.
     */
    @SuppressWarnings("unchecked")
    public ListArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void add(E element) {
        add(size, element);
    }

    @Override
    public void add(int index, E element) {
        if(element == null) throw new IllegalArgumentException("This list does not accept null elements.");
        checkPositionIndex(index);

        ensureCapacity();

        // Make room at the given index, shifting the following elements to the right.
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = element;
        size++;
    }

    @Override
    public E get(int index) {
        checkElementIndex(index);

        return elements[index];
    }

    @Override
    public E set(int index, E element) {
        if(element == null) throw new IllegalArgumentException("This list does not accept null elements.");
        checkElementIndex(index);

        E previous = elements[index];
        elements[index] = element;
        return previous;
    }

    @Override
    public E remove(int index) {
        checkElementIndex(index);

        E element = elements[index];
        // Close the gap by shifting the following elements to the left.
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        shrink();
        return element;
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
     * Returns the canonical representation described by {@link List}: elements
     * from first to last, for example {@code [1, 2, 3]}; an empty list is
     * represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            result.append(elements[i]);
            if (i < size - 1) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }

    /**
     * Validates an index for an insertion, where {@code size} is a valid
     * position (append at the end).
     */
    private void checkPositionIndex(int index) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range [0, " + size + "].");
        }
    }

    /**
     * Validates an index that must refer to an existing element.
     */
    private void checkElementIndex(int index) {
        if(index < 0 || index >= size) {
            if(size == 0) {
                throw new IndexOutOfBoundsException(
                        "Index " + index + " is out of range: the list is empty.");
            }

            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range [0, " + (size - 1) + "].");
        }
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
