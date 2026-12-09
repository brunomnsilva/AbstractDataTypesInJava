package com.brunomnsilva.adt.list;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class ListContractTest {

    protected abstract List<Integer> newList();

    @Test
    void newListIsEmpty() {
        List<Integer> list = newList();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void addAppendsToTheEnd() {
        List<Integer> list = newList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertFalse(list.isEmpty());
        assertEquals(3, list.size());
        assertEquals(10, list.get(0).intValue());
        assertEquals(20, list.get(1).intValue());
        assertEquals(30, list.get(2).intValue());
    }

    @Test
    void addAtIndexShiftsElementsToTheRight() {
        List<Integer> list = newList();
        list.add(1);
        list.add(3);

        list.add(1, 2);

        assertEquals(3, list.size());
        assertEquals(1, list.get(0).intValue());
        assertEquals(2, list.get(1).intValue());
        assertEquals(3, list.get(2).intValue());
    }

    @Test
    void addAtSizeAppendsAndAddAtZeroPrepends() {
        List<Integer> list = newList();
        list.add(2);
        list.add(3);

        list.add(0, 1);
        list.add(list.size(), 4);

        assertEquals(4, list.size());
        assertEquals(1, list.get(0).intValue());
        assertEquals(2, list.get(1).intValue());
        assertEquals(3, list.get(2).intValue());
        assertEquals(4, list.get(3).intValue());
    }

    @Test
    void setReplacesTheElementAndReturnsThePreviousOne() {
        List<Integer> list = newList();
        list.add(10);
        list.add(20);

        assertEquals(10, list.set(0, 99).intValue());

        assertEquals(2, list.size());
        assertEquals(99, list.get(0).intValue());
        assertEquals(20, list.get(1).intValue());
    }

    @Test
    void removeReturnsTheElementAndShiftsElementsToTheLeft() {
        List<Integer> list = newList();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(2, list.remove(1).intValue());

        assertEquals(2, list.size());
        assertEquals(1, list.get(0).intValue());
        assertEquals(3, list.get(1).intValue());
    }

    @Test
    void removeFirstAndLastElements() {
        List<Integer> list = newList();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(1, list.remove(0).intValue());
        assertEquals(3, list.remove(1).intValue());

        assertEquals(1, list.size());
        assertEquals(2, list.get(0).intValue());
    }

    @Test
    void duplicatesAreAllowed() {
        List<Integer> list = newList();

        list.add(7);
        list.add(7);
        list.add(7);

        assertEquals(3, list.size());
        assertEquals(7, list.get(0).intValue());
        assertEquals(7, list.get(1).intValue());
        assertEquals(7, list.get(2).intValue());
    }

    @Test
    void addNullThrows() {
        List<Integer> list = newList();

        assertThrows(IllegalArgumentException.class, () -> list.add(null));
    }

    @Test
    void addNullAtIndexThrows() {
        List<Integer> list = newList();

        assertThrows(IllegalArgumentException.class, () -> list.add(0, null));
    }

    @Test
    void setNullThrows() {
        List<Integer> list = newList();
        list.add(1);

        assertThrows(IllegalArgumentException.class, () -> list.set(0, null));

        assertEquals(1, list.size());
        assertEquals(1, list.get(0).intValue());
    }

    @Test
    void addAtIndexOutOfRangeThrows() {
        List<Integer> list = newList();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 2));

        assertEquals(1, list.size());
        assertEquals(1, list.get(0).intValue());
    }

    @Test
    void getWithInvalidIndexThrows() {
        List<Integer> list = newList();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    void setWithInvalidIndexThrows() {
        List<Integer> list = newList();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.set(-1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(1, 2));
    }

    @Test
    void removeWithInvalidIndexThrows() {
        List<Integer> list = newList();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    @Test
    void getOnEmptyListThrows() {
        List<Integer> list = newList();

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }

    @Test
    void handlesManyElements() {
        List<Integer> list = newList();
        int numberOfElements = 10_000;

        for (int i = 1; i <= numberOfElements; i++) {
            list.add(i);
        }

        assertEquals(numberOfElements, list.size());
        for (int i = 0; i < numberOfElements; i++) {
            assertEquals(i + 1, list.get(i).intValue());
        }
        for (int i = 0; i < numberOfElements; i++) {
            assertEquals(i + 1, list.remove(0).intValue());
        }
        assertTrue(list.isEmpty());
    }

    @Test
    void clearRemovesAllElements() {
        List<Integer> list = newList();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void clearOnEmptyListIsNoOp() {
        List<Integer> list = newList();

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void listIsReusableAfterClear() {
        List<Integer> list = newList();
        for (int i = 1; i <= 250; i++) {
            list.add(i);
        }

        list.clear();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(3, list.size());
        assertEquals(1, list.get(0).intValue());
        assertEquals(2, list.get(1).intValue());
        assertEquals(3, list.get(2).intValue());
    }

    @Test
    void matchesArrayListForRandomOperations() {
        List<Integer> list = newList();
        java.util.List<Integer> model = new ArrayList<>();
        Random random = new Random(42);
        int nextValue = 1;

        for (int step = 0; step < 5_000; step++) {
            int operation = model.isEmpty() ? 0 : random.nextInt(6);

            switch (operation) {
                case 0 -> {
                    list.add(nextValue);
                    model.add(nextValue);
                    nextValue++;
                }
                case 1 -> {
                    int index = random.nextInt(model.size() + 1);
                    list.add(index, nextValue);
                    model.add(index, nextValue);
                    nextValue++;
                }
                case 2 -> {
                    int index = random.nextInt(model.size());
                    assertEquals(model.get(index).intValue(), list.get(index).intValue());
                }
                case 3 -> {
                    int index = random.nextInt(model.size());
                    int value = nextValue++;
                    assertEquals(model.set(index, value).intValue(), list.set(index, value).intValue());
                }
                case 4 -> {
                    int index = random.nextInt(model.size());
                    assertEquals(model.remove(index).intValue(), list.remove(index).intValue());
                }
                default -> {
                    list.clear();
                    model.clear();
                }
            }

            assertEquals(model.size(), list.size());
            assertEquals(model.isEmpty(), list.isEmpty());

            if (!model.isEmpty()) {
                int index = random.nextInt(model.size());
                assertEquals(model.get(index).intValue(), list.get(index).intValue());
            }

            // Keep the list small enough for the full comparison below to stay cheap.
            if (model.size() > 200) {
                list.clear();
                model.clear();
            }
        }

        assertEquals(model.size(), list.size());
        for (int i = 0; i < model.size(); i++) {
            assertEquals(model.get(i).intValue(), list.get(i).intValue());
        }
    }

    @Test
    void toStringUsesCanonicalRepresentation() {
        List<Integer> list = newList();

        assertEquals("[]", list.toString());

        list.add(1);
        list.add(2);
        list.add(3);
        assertEquals("[1, 2, 3]", list.toString());

        list.remove(1);
        assertEquals("[1, 3]", list.toString());

        list.clear();
        assertEquals("[]", list.toString());
    }
}
