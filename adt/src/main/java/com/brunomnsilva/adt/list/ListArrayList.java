package com.brunomnsilva.adt.list;

/**
 * Array-based {@link List} implementation.
 *
 * @param <E> the type of elements stored in the list
 */
public class ListArrayList<E> implements List<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public ListArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void add(E element) {
        throw new UnsupportedOperationException("TODO: implement add(E)");
    }

    @Override
    public void add(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement add(int, E)");
    }

    @Override
    public E get(int index) {
        throw new UnsupportedOperationException("TODO: implement get");
    }

    @Override
    public E set(int index, E element) {
        throw new UnsupportedOperationException("TODO: implement set");
    }

    @Override
    public E remove(int index) {
        throw new UnsupportedOperationException("TODO: implement remove");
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
}
