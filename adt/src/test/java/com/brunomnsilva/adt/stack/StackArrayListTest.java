package com.brunomnsilva.adt.stack;

class StackArrayListTest extends StackContractTest {

    @Override
    protected Stack<Integer> newStack() {
        return new StackArrayList<>();
    }
}
