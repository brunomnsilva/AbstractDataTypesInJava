package com.brunomnsilva.adt.list;

class ListArrayListTest extends ListContractTest {

    @Override
    protected List<Integer> newList() {
        return new ListArrayList<>();
    }
}
