package com.brunomnsilva.stack;

class StackLinkedListTest extends StackContractTest {

    @Override
    protected Stack<Integer> newStack() {
        return new StackLinkedList<>();
    }
}
