package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MapBinarySearchTreeTest extends MapContractTest {

    @Override
    protected Map<Integer, String> newMap() {
        return new MapBinarySearchTree<>();
    }

    @Test
    void keysAreReturnedInAscendingOrder() {
        Map<Integer, String> map = newMap();
        map.put(3, "three");
        map.put(1, "one");
        map.put(2, "two");
        map.put(5, "five");
        map.put(4, "four");

        List<Integer> keys = map.keys();

        assertEquals(5, keys.size());
        for (int i = 0; i < keys.size(); i++) {
            assertEquals(i + 1, keys.get(i).intValue());
        }
    }

    @Test
    void removingNodeWithTwoChildrenKeepsSizeConsistent() {
        Map<Integer, String> map = newMap();
        map.put(2, "two");
        map.put(1, "one");
        map.put(3, "three");

        assertEquals("two", map.remove(2));

        assertEquals(2, map.size());
        assertEquals("one", map.get(1));
        assertEquals("three", map.get(3));
    }
}
