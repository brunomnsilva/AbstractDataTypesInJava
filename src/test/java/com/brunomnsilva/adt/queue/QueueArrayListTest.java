package com.brunomnsilva.adt.queue;

class QueueArrayListTest extends QueueContractTest {

    @Override
    protected Queue<Integer> newQueue() {
        return new QueueArrayList<>();
    }
}
