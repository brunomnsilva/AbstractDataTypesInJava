package com.brunomnsilva.adt.list;

class ListLinkedListTest extends ListContractTest {

    @Override
    protected List<Integer> newList() {
        return new ListLinkedList<>();
    }
}
