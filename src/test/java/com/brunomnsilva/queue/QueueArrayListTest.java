package com.brunomnsilva.queue;

class QueueArrayListTest extends QueueContractTest {

    @Override
    protected Queue<Integer> newQueue() {
        return new QueueArrayList<>();
    }
}
