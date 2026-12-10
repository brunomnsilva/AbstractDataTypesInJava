package com.brunomnsilva.adt.queue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QueueCircularArrayTest extends QueueContractTest {

    @Override
    protected Queue<Integer> newQueue() {
        return new QueueCircularArray<>();
    }

    @Test
    void wrapsAroundArrayBounds() {
        Queue<Integer> queue = newQueue();

        for (int i = 1; i <= 100; i++) {
            queue.enqueue(i);
        }
        for (int i = 1; i <= 50; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }
        for (int i = 101; i <= 150; i++) {
            queue.enqueue(i);
        }
        for (int i = 51; i <= 100; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }
        for (int i = 151; i <= 200; i++) {
            queue.enqueue(i);
        }
        for (int i = 101; i <= 200; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }

        assertTrue(queue.isEmpty());
    }
}
