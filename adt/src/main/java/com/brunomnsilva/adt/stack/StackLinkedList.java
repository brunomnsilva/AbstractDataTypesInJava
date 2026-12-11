package com.brunomnsilva.adt.stack;

import java.util.NoSuchElementException;

/**
 * Linked-list {@link Stack} implementation.
 *
 * <p>Each element is stored in a node that references the element below it.
 * Pushing and popping only update the {@code top} reference, so both are
 * constant time and no resizing is required. Space usage is O(n), with one
 * node per element.</p>
 *
 * <p>{@code clear()} simply drops the {@code top} reference, letting the
 * garbage collector reclaim the chain.</p>
 *
 * @param <E> the type of elements stored in the stack
 */
public class StackLinkedList<E> implements Stack<E> {

    private Node<E> top;
    private int size;

    /**
     * Creates an empty stack.
     */
    public StackLinkedList() {
        top = null;
        size = 0;
    }

    @Override
    public void push(E element) {
        if(element == null) throw new IllegalArgumentException("This stack does not accept null elements.");

        top = new Node<>(element, top);
        size++;
    }

    @Override
    public E pop() {
        if(isEmpty()) throw new NoSuchElementException("The stack is empty.");

        E element = top.element;
        top = top.next;
        size--;

        return element;
    }

    @Override
    public E peek() {
        if(isEmpty()) throw new NoSuchElementException("The stack is empty.");

        return top.element;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    @Override
    public void clear() {
        top = null;
        size = 0;
    }

    /**
     * Returns the canonical representation described by {@link Stack}: elements
     * from top to bottom, for example {@code [3, 2, 1]}; an empty stack is
     * represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<E> current = top;
        while (current != null) {
            result.append(current.element);
            if (current.next != null) {
                result.append(", ");
            }
            current = current.next;
        }
        return result.append("]").toString();
    }

    private static class Node<E> {
        private final E element;
        private final Node<E> next;

        Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }
    }
}
