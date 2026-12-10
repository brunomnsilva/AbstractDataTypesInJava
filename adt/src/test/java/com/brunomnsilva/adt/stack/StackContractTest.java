package com.brunomnsilva.adt.stack;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class StackContractTest {

    protected abstract Stack<Integer> newStack();

    @Test
    void newStackIsEmpty() {
        Stack<Integer> stack = newStack();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void pushIncreasesSizeAndUpdatesPeek() {
        Stack<Integer> stack = newStack();

        stack.push(10);

        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertEquals(10, stack.peek().intValue());
    }

    @Test
    void popReturnsElementsInLifoOrder() {
        Stack<Integer> stack = newStack();
        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }

        for (int i = 5; i >= 1; i--) {
            assertEquals(i, stack.pop().intValue());
        }

        assertTrue(stack.isEmpty());
    }

    @Test
    void peekDoesNotRemoveElement() {
        Stack<Integer> stack = newStack();
        stack.push(42);

        assertEquals(42, stack.peek().intValue());
        assertEquals(1, stack.size());
    }

    @Test
    void popOnEmptyStackThrows() {
        Stack<Integer> stack = newStack();

        assertThrows(NoSuchElementException.class, () -> stack.pop());
    }

    @Test
    void peekOnEmptyStackThrows() {
        Stack<Integer> stack = newStack();

        assertThrows(NoSuchElementException.class, () -> stack.peek());
    }

    @Test
    void pushNullThrows() {
        Stack<Integer> stack = newStack();

        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    @Test
    void rejectedNullPushDoesNotChangeStack() {
        Stack<Integer> stack = newStack();
        stack.push(7);

        assertThrows(IllegalArgumentException.class, () -> stack.push(null));

        assertEquals(1, stack.size());
        assertEquals(7, stack.peek().intValue());
    }

    @Test
    void growsBeyondInitialCapacity() {
        Stack<Integer> stack = newStack();
        int numberOfElements = 10_000;

        for (int i = 1; i <= numberOfElements; i++) {
            stack.push(i);
        }

        assertEquals(numberOfElements, stack.size());
        for (int i = numberOfElements; i >= 1; i--) {
            assertEquals(i, stack.pop().intValue());
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    void clearRemovesAllElements() {
        Stack<Integer> stack = newStack();
        for (int i = 1; i <= 10; i++) {
            stack.push(i);
        }

        stack.clear();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void clearOnEmptyStackIsNoOp() {
        Stack<Integer> stack = newStack();

        stack.clear();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void stackIsReusableAfterClear() {
        Stack<Integer> stack = newStack();
        for (int i = 1; i <= 250; i++) {
            stack.push(i);
        }

        stack.clear();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.size());
        assertEquals(3, stack.pop().intValue());
        assertEquals(2, stack.pop().intValue());
        assertEquals(1, stack.pop().intValue());
        assertTrue(stack.isEmpty());
    }

    @Test
    void matchesArrayDequeForRandomOperations() {
        Stack<Integer> stack = newStack();
        Deque<Integer> model = new ArrayDeque<>();
        Random random = new Random(42);
        int nextValue = 1;

        for (int step = 0; step < 5_000; step++) {
            int operation = model.isEmpty() ? 0 : random.nextInt(4);

            switch (operation) {
                case 0 -> {
                    stack.push(nextValue);
                    model.push(nextValue);
                    nextValue++;
                }
                case 1 -> assertEquals(model.pop().intValue(), stack.pop().intValue());
                case 2 -> assertEquals(model.peek().intValue(), stack.peek().intValue());
                default -> {
                    stack.clear();
                    model.clear();
                }
            }

            assertEquals(model.size(), stack.size());
            assertEquals(model.isEmpty(), stack.isEmpty());
        }

        while (!model.isEmpty()) {
            assertEquals(model.pop().intValue(), stack.pop().intValue());
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    void toStringUsesCanonicalRepresentation() {
        Stack<Integer> stack = newStack();

        assertEquals("[]", stack.toString());

        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals("[3, 2, 1]", stack.toString());

        stack.pop();
        assertEquals("[2, 1]", stack.toString());

        stack.clear();
        assertEquals("[]", stack.toString());
    }
}
