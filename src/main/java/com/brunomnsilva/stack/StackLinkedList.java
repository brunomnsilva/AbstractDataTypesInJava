package com.brunomnsilva.stack;

import java.util.NoSuchElementException;

public class StackLinkedList<E> implements Stack<E> {

    private Node top;
    private int size;

    public StackLinkedList() {
        top = null;
        size = 0;
    }

    @Override
    public void push(E element) {
        if(element == null) throw new IllegalArgumentException("Cannot accept null.");

        Node newTop = new Node(element, top);
        top = newTop;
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

    private class Node {
        E element;
        Node next;

        public Node(E element, Node next) {
            this.element = element;
            this.next = next;
        }
    }
}
