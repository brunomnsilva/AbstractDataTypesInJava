package com.brunomnsilva.adt.queue;

class QueueLinkedListTest extends QueueContractTest {

    @Override
    protected Queue<Integer> newQueue() {
        return new QueueLinkedList<>();
    }
}
