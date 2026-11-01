package com.brunomnsilva.queue;

class QueueLinkedListTest extends QueueContractTest {

    @Override
    protected Queue<Integer> newQueue() {
        return new QueueLinkedList<>();
    }
}
