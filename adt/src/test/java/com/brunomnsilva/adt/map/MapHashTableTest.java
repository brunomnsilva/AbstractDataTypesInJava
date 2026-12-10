package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MapHashTableTest extends MapContractTest {

    @Override
    protected Map<Integer, String> newMap() {
        return new MapHashTable<>();
    }

    @Test
    void equalKeysInDifferentInstancesShareTheMapping() {
        Map<String, Integer> map = new MapHashTable<>();

        map.put(new String("key"), 1);

        assertEquals(1, map.put(new String("key"), 2).intValue());
        assertEquals(1, map.size());
        assertEquals(2, map.get(new String("key")).intValue());
        assertTrue(map.containsKey(new String("key")));
    }

    @Test
    void handlesKeysThatAllCollide() {
        Map<ConstantHashKey, String> map = new MapHashTable<>();
        int numberOfKeys = 50;

        for (int i = 0; i < numberOfKeys; i++) {
            assertNull(map.put(new ConstantHashKey(i), "value" + i));
        }
        assertEquals(numberOfKeys, map.size());

        for (int i = 0; i < numberOfKeys; i++) {
            assertEquals("value" + i, map.get(new ConstantHashKey(i)));
            assertTrue(map.containsKey(new ConstantHashKey(i)));
        }

        for (int i = 0; i < numberOfKeys; i += 2) {
            assertEquals("value" + i, map.remove(new ConstantHashKey(i)));
        }
        assertEquals(numberOfKeys / 2, map.size());

        for (int i = 0; i < numberOfKeys; i++) {
            if(i % 2 == 0) {
                assertNull(map.get(new ConstantHashKey(i)));
            } else {
                assertEquals("value" + i, map.get(new ConstantHashKey(i)));
            }
        }
    }

    @Test
    void removesHeadMiddleAndTailOfACollisionChain() {
        Map<ConstantHashKey, String> map = new MapHashTable<>();
        for (int i = 0; i < 5; i++) {
            map.put(new ConstantHashKey(i), "value" + i);
        }

        // New keys are prepended, so 4 is the head and 0 is the tail.
        assertEquals("value4", map.remove(new ConstantHashKey(4)));
        assertEquals("value2", map.remove(new ConstantHashKey(2)));
        assertEquals("value0", map.remove(new ConstantHashKey(0)));

        assertEquals(2, map.size());
        assertNull(map.get(new ConstantHashKey(4)));
        assertEquals("value1", map.get(new ConstantHashKey(1)));
        assertEquals("value3", map.get(new ConstantHashKey(3)));
    }

    @Test
    void handlesIntegerMinValueHashCode() {
        Map<MinValueHashKey, String> map = new MapHashTable<>();

        map.put(new MinValueHashKey(1), "one");

        assertEquals("one", map.get(new MinValueHashKey(1)));
        assertTrue(map.containsKey(new MinValueHashKey(1)));
        assertEquals("one", map.remove(new MinValueHashKey(1)));
        assertTrue(map.isEmpty());
    }

    @Test
    void rehashesWhenTheLoadFactorIsExceeded() {
        Map<Integer, String> map = new MapHashTable<>();
        int numberOfEntries = 1_000;

        for (int i = 0; i < numberOfEntries; i++) {
            map.put(i, "value" + i);
        }

        assertEquals(numberOfEntries, map.size());
        assertEquals(numberOfEntries, map.keys().size());
        for (int i = 0; i < numberOfEntries; i++) {
            assertEquals("value" + i, map.get(i));
        }
    }

    @Test
    void valuesStayAlignedWithKeysWhenKeysCollide() {
        Map<ConstantHashKey, String> map = new MapHashTable<>();
        for (int i = 0; i < 20; i++) {
            map.put(new ConstantHashKey(i), "value" + i);
        }

        List<ConstantHashKey> keys = map.keys();
        List<String> values = map.values();

        assertEquals(keys.size(), values.size());
        for (int i = 0; i < keys.size(); i++) {
            assertEquals(map.get(keys.get(i)), values.get(i));
        }
    }

    @Test
    void isReusableAfterClear() {
        Map<Integer, String> map = newMap();
        for (int i = 0; i < 100; i++) {
            map.put(i, "value" + i);
        }

        map.clear();
        map.put(1, "one");

        assertFalse(map.isEmpty());
        assertEquals(1, map.size());
        assertEquals("one", map.get(1));
    }

    /**
     * A key whose hash code never depends on its identity, forcing every
     * entry into the same bucket.
     */
    private record ConstantHashKey(int id) {
        @Override
        public int hashCode() {
            return 42;
        }
    }

    /**
     * A key with the one hash code that breaks {@code Math.abs(...)}.
     */
    private record MinValueHashKey(int id) {
        @Override
        public int hashCode() {
            return Integer.MIN_VALUE;
        }
    }
}
