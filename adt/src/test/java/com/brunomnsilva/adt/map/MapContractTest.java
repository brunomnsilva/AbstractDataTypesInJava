package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class MapContractTest {

    protected abstract Map<Integer, String> newMap();

    @Test
    void newMapIsEmpty() {
        Map<Integer, String> map = newMap();

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertEquals(0, map.keys().size());
        assertEquals(0, map.values().size());
    }

    @Test
    void putNewKeyIncreasesSize() {
        Map<Integer, String> map = newMap();

        assertNull(map.put(1, "one"));

        assertFalse(map.isEmpty());
        assertEquals(1, map.size());
        assertEquals("one", map.get(1));
    }

    @Test
    void putExistingKeyReplacesValueAndKeepsSize() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");

        assertEquals("one", map.put(1, "uno"));

        assertEquals(1, map.size());
        assertEquals("uno", map.get(1));
    }

    @Test
    void getReturnsNullForAbsentKey() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");

        assertNull(map.get(2));
    }

    @Test
    void removeReturnsValueAndDecreasesSize() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");
        map.put(2, "two");

        assertEquals("one", map.remove(1));

        assertEquals(1, map.size());
        assertNull(map.get(1));
        assertEquals("two", map.get(2));
    }

    @Test
    void removeAbsentKeyReturnsNull() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");

        assertNull(map.remove(2));
        assertEquals(1, map.size());
    }

    @Test
    void containsKeyReflectsPresence() {
        Map<Integer, String> map = newMap();

        assertFalse(map.containsKey(1));

        map.put(1, "one");
        assertTrue(map.containsKey(1));

        map.remove(1);
        assertFalse(map.containsKey(1));
    }

    @Test
    void removedKeyCanBeInsertedAgain() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");
        map.remove(1);

        assertNull(map.put(1, "uno"));

        assertEquals(1, map.size());
        assertEquals("uno", map.get(1));
    }

    @Test
    void nullKeyIsRejectedByEveryOperation() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");

        assertThrows(IllegalArgumentException.class, () -> map.put(null, "value"));
        assertThrows(IllegalArgumentException.class, () -> map.get(null));
        assertThrows(IllegalArgumentException.class, () -> map.remove(null));
        assertThrows(IllegalArgumentException.class, () -> map.containsKey(null));

        assertEquals(1, map.size());
        assertEquals("one", map.get(1));
    }

    @Test
    void nullValueIsRejectedAndDoesNotChangeMap() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");

        assertThrows(IllegalArgumentException.class, () -> map.put(2, null));
        assertThrows(IllegalArgumentException.class, () -> map.put(1, null));

        assertEquals(1, map.size());
        assertEquals("one", map.get(1));
        assertFalse(map.containsKey(2));
    }

    @Test
    void keysContainsEveryKey() {
        Map<Integer, String> map = newMap();
        map.put(3, "three");
        map.put(1, "one");
        map.put(2, "two");

        assertEquals(java.util.List.of(1, 2, 3), sortedKeys(map));
    }

    @Test
    void valuesAreAlignedWithKeys() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");

        List<Integer> keys = map.keys();
        List<String> values = map.values();

        assertEquals(keys.size(), values.size());
        for (int i = 0; i < keys.size(); i++) {
            assertEquals(map.get(keys.get(i)), values.get(i));
        }
    }

    @Test
    void keysAndValuesAreSnapshots() {
        Map<Integer, String> map = newMap();
        map.put(1, "one");
        map.put(2, "two");

        List<Integer> keys = map.keys();
        List<String> values = map.values();

        map.put(3, "three");
        map.remove(1);

        assertEquals(2, keys.size());
        assertEquals(2, values.size());
        assertEquals(Set.of(1, 2), new HashSet<>(asJavaList(keys)));
        assertEquals(Set.of("one", "two"), new HashSet<>(asJavaList(values)));
    }

    @Test
    void clearRemovesAllMappings() {
        Map<Integer, String> map = newMap();
        for (int i = 1; i <= 10; i++) {
            map.put(i, "value" + i);
        }

        map.clear();

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertEquals(0, map.keys().size());
        assertEquals(0, map.values().size());
    }

    @Test
    void clearOnEmptyMapIsNoOp() {
        Map<Integer, String> map = newMap();

        map.clear();

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }

    @Test
    void mapIsReusableAfterClear() {
        Map<Integer, String> map = newMap();
        for (int i = 1; i <= 250; i++) {
            map.put(i, "value" + i);
        }

        map.clear();
        map.put(1, "one");
        map.put(2, "two");

        assertEquals(2, map.size());
        assertEquals("one", map.get(1));
        assertEquals("two", map.get(2));
    }

    @Test
    void handlesManyEntries() {
        Map<Integer, String> map = newMap();
        // Kept small enough that a degenerate binary-search tree stays well
        // within the recursion depth of the test thread.
        int numberOfEntries = 500;

        for (int i = 1; i <= numberOfEntries; i++) {
            map.put(i, "value" + i);
        }

        assertEquals(numberOfEntries, map.size());
        assertEquals(numberOfEntries, map.keys().size());
        for (int i = 1; i <= numberOfEntries; i++) {
            assertEquals("value" + i, map.get(i));
            assertTrue(map.containsKey(i));
        }

        for (int i = 1; i <= numberOfEntries; i++) {
            assertEquals("value" + i, map.remove(i));
        }
        assertTrue(map.isEmpty());
    }

    @Test
    void matchesHashMapForRandomOperations() {
        Map<Integer, String> map = newMap();
        HashMap<Integer, String> model = new HashMap<>();
        Random random = new Random(42);

        for (int step = 0; step < 5_000; step++) {
            int key = random.nextInt(50);

            switch (random.nextInt(5)) {
                case 0 -> {
                    String value = "value" + random.nextInt(100);
                    assertEquals(model.put(key, value), map.put(key, value));
                }
                case 1 -> assertEquals(model.get(key), map.get(key));
                case 2 -> assertEquals(model.remove(key), map.remove(key));
                case 3 -> assertEquals(model.containsKey(key), map.containsKey(key));
                default -> {
                    map.clear();
                    model.clear();
                }
            }

            assertEquals(model.size(), map.size());
            assertEquals(model.isEmpty(), map.isEmpty());
            assertEquals(model.keySet(), new HashSet<>(asJavaList(map.keys())));
        }

        for (Integer key : model.keySet()) {
            assertEquals(model.get(key), map.get(key));
        }
    }

    @Test
    void toStringUsesCanonicalRepresentation() {
        Map<Integer, String> map = newMap();

        assertEquals("{}", map.toString());

        map.put(1, "one");
        map.put(2, "two");
        assertEquals(expectedString(map), map.toString());

        map.remove(1);
        assertEquals(expectedString(map), map.toString());

        map.clear();
        assertEquals("{}", map.toString());
    }

    private static String expectedString(Map<Integer, String> map) {
        List<Integer> keys = map.keys();
        List<String> values = map.values();
        StringBuilder result = new StringBuilder("{");

        for (int i = 0; i < keys.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(keys.get(i)).append("=").append(values.get(i));
        }

        return result.append("}").toString();
    }

    private static java.util.List<Integer> sortedKeys(Map<Integer, String> map) {
        java.util.List<Integer> result = asJavaList(map.keys());
        result.sort(null);
        return result;
    }

    private static <E> java.util.List<E> asJavaList(List<E> list) {
        java.util.List<E> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            result.add(list.get(i));
        }
        return result;
    }
}
