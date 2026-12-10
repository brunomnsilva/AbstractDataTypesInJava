package com.brunomnsilva.adt.stack;

class StackLinkedListTest extends StackContractTest {

    @Override
    protected Stack<Integer> newStack() {
        return new StackLinkedList<>();
    }
}
