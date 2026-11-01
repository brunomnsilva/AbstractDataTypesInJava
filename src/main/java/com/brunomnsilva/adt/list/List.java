package com.brunomnsilva.adt.list;

/**
 * An ordered collection in which each element is identified by its index.
 *
 * <p>Elements are kept in insertion order. The first element has index 0 and
 * the last element has index {@code size() - 1}. Duplicate elements are
 * allowed.</p>
 *
 * <p>Implementations of this contract do not accept {@code null} elements.</p>
 *
 * @param <E> the type of elements stored in the list
 */
public interface List<E> {

    /**
     * Appends an element at the end of the list.
     *
     * @param element the element to append
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    void add(E element);

    /**
     * Inserts an element at the given index, shifting the element currently at
     * that index, and all subsequent elements, one position to the right.
     *
     * @param index   the position at which to insert the element, from 0 to
     *                {@link #size()} inclusive
     * @param element the element to insert
     * @throws IndexOutOfBoundsException if {@code index < 0 || index > size()}
     * @throws IllegalArgumentException  if {@code element} is {@code null}
     */
    void add(int index, E element);

    /**
     * Returns the element at the given index, without removing it.
     *
     * @param index the position of the element, from 0 to {@code size() - 1}
     * @return the element at the given index
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     */
    E get(int index);

    /**
     * Replaces the element at the given index.
     *
     * @param index   the position of the element to replace, from 0 to
     *                {@code size() - 1}
     * @param element the new element
     * @return the element previously stored at the given index
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     * @throws IllegalArgumentException  if {@code element} is {@code null}
     */
    E set(int index, E element);

    /**
     * Removes and returns the element at the given index, shifting the
     * subsequent elements one position to the left.
     *
     * @param index the position of the element to remove, from 0 to
     *              {@code size() - 1}
     * @return the removed element
     * @throws IndexOutOfBoundsException if {@code index < 0 || index >= size()}
     */
    E remove(int index);

    /**
     * Returns the number of elements in the list.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Checks whether the list is empty.
     *
     * @return true if the list is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all elements from the list.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();
}
