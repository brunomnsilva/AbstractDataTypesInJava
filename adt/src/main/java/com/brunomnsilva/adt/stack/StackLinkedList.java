package com.brunomnsilva.adt.stack;

/**
 * Linked-list {@link Stack} implementation.
 *
 * @param <E> the type of elements stored in the stack
 */
public class StackLinkedList<E> implements Stack<E> {

    private Node<E> top;
    private int size;

    public StackLinkedList() {
        top = null;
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
