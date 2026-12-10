package com.brunomnsilva.adt.map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MapArrayListTest extends MapContractTest {

    @Override
    protected Map<Integer, String> newMap() {
        return new MapArrayList<>();
    }

    @Test
    void keysAreComparedWithEquals() {
        Map<String, Integer> map = new MapArrayList<>();

        map.put(new String("key"), 1);

        assertEquals(1, map.get(new String("key")).intValue());
        assertTrue(map.containsKey(new String("key")));
    }
}
