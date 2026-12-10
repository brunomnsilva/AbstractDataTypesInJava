package com.brunomnsilva.adt.queue;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class QueueContractTest {

    protected abstract Queue<Integer> newQueue();

    @Test
    void newQueueIsEmpty() {
        Queue<Integer> queue = newQueue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void enqueueIncreasesSizeAndUpdatesFront() {
        Queue<Integer> queue = newQueue();

        queue.enqueue(10);

        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(10, queue.front().intValue());
    }

    @Test
    void dequeueReturnsElementsInFifoOrder() {
        Queue<Integer> queue = newQueue();
        for (int i = 1; i <= 5; i++) {
            queue.enqueue(i);
        }

        for (int i = 1; i <= 5; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }

        assertTrue(queue.isEmpty());
    }

    @Test
    void frontDoesNotRemoveElement() {
        Queue<Integer> queue = newQueue();
        queue.enqueue(42);

        assertEquals(42, queue.front().intValue());
        assertEquals(1, queue.size());
    }

    @Test
    void dequeueOnEmptyQueueThrows() {
        Queue<Integer> queue = newQueue();

        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }

    @Test
    void frontOnEmptyQueueThrows() {
        Queue<Integer> queue = newQueue();

        assertThrows(NoSuchElementException.class, () -> queue.front());
    }

    @Test
    void enqueueNullThrows() {
        Queue<Integer> queue = newQueue();

        assertThrows(IllegalArgumentException.class, () -> queue.enqueue(null));
    }

    @Test
    void rejectedNullEnqueueDoesNotChangeQueue() {
        Queue<Integer> queue = newQueue();
        queue.enqueue(7);

        assertThrows(IllegalArgumentException.class, () -> queue.enqueue(null));

        assertEquals(1, queue.size());
        assertEquals(7, queue.front().intValue());
    }

    @Test
    void handlesManyElements() {
        Queue<Integer> queue = newQueue();
        int numberOfElements = 10_000;

        for (int i = 1; i <= numberOfElements; i++) {
            queue.enqueue(i);
        }

        assertEquals(numberOfElements, queue.size());
        for (int i = 1; i <= numberOfElements; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void clearRemovesAllElements() {
        Queue<Integer> queue = newQueue();
        for (int i = 1; i <= 10; i++) {
            queue.enqueue(i);
        }

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void clearOnEmptyQueueIsNoOp() {
        Queue<Integer> queue = newQueue();

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void queueIsReusableAfterClear() {
        Queue<Integer> queue = newQueue();
        for (int i = 1; i <= 250; i++) {
            queue.enqueue(i);
        }

        queue.clear();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        assertEquals(3, queue.size());
        assertEquals(1, queue.dequeue().intValue());
        assertEquals(2, queue.dequeue().intValue());
        assertEquals(3, queue.dequeue().intValue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void matchesArrayDequeForRandomOperations() {
        Queue<Integer> queue = newQueue();
        Deque<Integer> model = new ArrayDeque<>();
        Random random = new Random(42);
        int nextValue = 1;

        for (int step = 0; step < 5_000; step++) {
            int operation = model.isEmpty() ? 0 : random.nextInt(4);

            switch (operation) {
                case 0 -> {
                    queue.enqueue(nextValue);
                    model.addLast(nextValue);
                    nextValue++;
                }
                case 1 -> assertEquals(model.removeFirst().intValue(), queue.dequeue().intValue());
                case 2 -> assertEquals(model.peekFirst().intValue(), queue.front().intValue());
                default -> {
                    queue.clear();
                    model.clear();
                }
            }

            assertEquals(model.size(), queue.size());
            assertEquals(model.isEmpty(), queue.isEmpty());
        }

        while (!model.isEmpty()) {
            assertEquals(model.removeFirst().intValue(), queue.dequeue().intValue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void toStringUsesCanonicalRepresentation() {
        Queue<Integer> queue = newQueue();

        assertEquals("[]", queue.toString());

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertEquals("[1, 2, 3]", queue.toString());

        queue.dequeue();
        assertEquals("[2, 3]", queue.toString());

        queue.clear();
        assertEquals("[]", queue.toString());
    }
}
