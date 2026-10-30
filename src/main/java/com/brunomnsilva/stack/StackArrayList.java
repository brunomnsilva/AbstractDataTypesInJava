package com.brunomnsilva.stack;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class StackArrayList<E> implements Stack<E> {

    private final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    public StackArrayList() {
        elements = (E[])new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void push(E element) {
        if(element == null) throw new IllegalArgumentException("Cannot accept null.");

        ensureCapacity();

        elements[size++] = element;
    }

    private void ensureCapacity() {
        if(size >= elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    @Override
    public E pop() {
        if(isEmpty()) throw new NoSuchElementException("The stack is empty.");

        E element = elements[size - 1];
        elements[size - 1] = null;
        size--;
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
        size = 0;
        if(elements.length > INITIAL_CAPACITY) {
            Arrays.fill(elements, null);
            elements = Arrays.copyOf(elements, INITIAL_CAPACITY);
        }
    }
}
