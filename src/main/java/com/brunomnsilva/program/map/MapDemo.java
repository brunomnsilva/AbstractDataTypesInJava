package com.brunomnsilva.program.map;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.map.Map;
import com.brunomnsilva.adt.map.MapArrayList;
import com.brunomnsilva.adt.map.MapBinarySearchTree;
import com.brunomnsilva.adt.map.MapHashTable;

import java.util.Locale;
import java.util.Random;

/**
 * Compares the three {@link Map} implementations side by side.
 *
 * <p>Usage: {@code MapDemo [numberOfEntries]}. The default number of entries
 * is 10,000. Entries are inserted, read and removed in a fixed shuffled order,
 * so every implementation receives the same workload and the binary-search
 * tree does not degenerate into a chain.</p>
 */
public class MapDemo {

    private static final int DEFAULT_ENTRIES = 10_000;
    private static final long RANDOM_SEED = 42;

    public static void main(String[] args) {
        int numberOfEntries;
        try {
            numberOfEntries = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_ENTRIES;
        } catch (NumberFormatException e) {
            printUsage();
            return;
        }

        if (numberOfEntries <= 0) {
            printUsage();
            return;
        }

        demonstrateKeyOrder();

        int[] keys = shuffledKeys(numberOfEntries);

        // Warm up the JIT so the measured runs are a little more comparable.
        measure("MapArrayList", new MapArrayList<>(), keys);
        measure("MapHashTable", new MapHashTable<>(), keys);
        measure("MapBinarySearchTree", new MapBinarySearchTree<>(), keys);

        Measurement arrayList = measure("MapArrayList", new MapArrayList<>(), keys);
        Measurement hashTable = measure("MapHashTable", new MapHashTable<>(), keys);
        Measurement binarySearchTree = measure("MapBinarySearchTree", new MapBinarySearchTree<>(), keys);

        printComparison(numberOfEntries, arrayList, hashTable, binarySearchTree);
    }

    /**
     * Shows that the contract leaves the key order unspecified, while each
     * implementation exposes a different order in practice.
     */
    private static void demonstrateKeyOrder() {
        int[] keys = {30, 10, 50, 20, 40};

        System.out.println("Key order for the same insertion sequence (30, 10, 50, 20, 40):");
        printKeys("MapArrayList", new MapArrayList<>(), keys);
        printKeys("MapHashTable", new MapHashTable<>(), keys);
        printKeys("MapBinarySearchTree", new MapBinarySearchTree<>(), keys);
        System.out.println();
    }

    private static void printKeys(String name, Map<Integer, String> map, int[] keys) {
        for (int key : keys) {
            map.put(key, "value" + key);
        }
        System.out.printf("%-20s keys: %s%n", name, map.keys());
    }

    /**
     * Returns the keys 1..n in a fixed shuffled order. Reusing the same order
     * for inserts, reads and removals keeps the comparison fair.
     */
    private static int[] shuffledKeys(int numberOfEntries) {
        int[] keys = new int[numberOfEntries];
        for (int i = 0; i < numberOfEntries; i++) {
            keys[i] = i + 1;
        }

        Random random = new Random(RANDOM_SEED);
        for (int i = keys.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int swap = keys[i];
            keys[i] = keys[j];
            keys[j] = swap;
        }
        return keys;
    }

    private static Measurement measure(String name, Map<Integer, String> map, int[] keys) {
        long putStart = System.nanoTime();
        for (int key : keys) {
            map.put(key, "value" + key);
        }
        long putNanos = System.nanoTime() - putStart;

        long checksum = 0;
        boolean valuesValid = true;
        long getStart = System.nanoTime();
        for (int key : keys) {
            String expected = "value" + key;
            String value = map.get(key);
            if (value == null || !value.equals(expected)) {
                valuesValid = false;
            } else {
                checksum += key;
            }
        }
        long getNanos = System.nanoTime() - getStart;

        int size = map.size();

        long keysStart = System.nanoTime();
        List<Integer> keySnapshot = map.keys();
        long keysNanos = System.nanoTime() - keysStart;

        boolean keysValid = keySnapshot.size() == keys.length;

        long removeChecksum = 0;
        boolean removalValid = true;
        long removeStart = System.nanoTime();
        for (int key : keys) {
            String expected = "value" + key;
            String value = map.remove(key);
            if (value == null || !value.equals(expected)) {
                removalValid = false;
            } else {
                removeChecksum += key;
            }
        }
        long removeNanos = System.nanoTime() - removeStart;

        long expectedChecksum = expectedChecksum(keys.length);
        boolean valid = valuesValid && keysValid && removalValid
                && checksum == expectedChecksum
                && removeChecksum == expectedChecksum
                && map.isEmpty();

        return new Measurement(name, keys.length, size, checksum, map.size(),
                putNanos, getNanos, keysNanos, removeNanos, valid);
    }

    private static void printComparison(int numberOfEntries, Measurement first,
                                        Measurement second, Measurement third) {
        System.out.printf(Locale.US,
                "%nComparison for %,d entries (second run; timings are indicative only)%n",
                numberOfEntries);
        System.out.printf(Locale.US,
                "%-20s %10s %10s %11s %12s %10s %15s %10s  %s%n",
                "Implementation", "Put (ms)", "Get (ms)", "Keys (ms)", "Remove (ms)",
                "Size", "Checksum", "Final size", "Status");
        first.printRow();
        second.printRow();
        third.printRow();
        System.out.printf(Locale.US, "Expected checksum: %,d%n", expectedChecksum(numberOfEntries));
    }

    private static long expectedChecksum(int numberOfEntries) {
        return (long) numberOfEntries * (numberOfEntries + 1L) / 2;
    }

    private static void printUsage() {
        System.out.println("Usage: MapDemo [numberOfEntries]");
        System.out.println("  numberOfEntries must be a positive integer (default: "
                + DEFAULT_ENTRIES + ").");
    }

    private static final class Measurement {
        private final String implementation;
        private final int expectedEntries;
        private final int size;
        private final long checksum;
        private final long expectedChecksum;
        private final int finalSize;
        private final boolean valid;
        private final double putMillis;
        private final double getMillis;
        private final double keysMillis;
        private final double removeMillis;

        private Measurement(String implementation, int expectedEntries, int size,
                            long checksum, int finalSize, long putNanos, long getNanos,
                            long keysNanos, long removeNanos, boolean valid) {
            this.implementation = implementation;
            this.expectedEntries = expectedEntries;
            this.size = size;
            this.checksum = checksum;
            this.expectedChecksum = (long) expectedEntries * (expectedEntries + 1L) / 2;
            this.finalSize = finalSize;
            this.valid = valid;
            this.putMillis = putNanos / 1_000_000.0;
            this.getMillis = getNanos / 1_000_000.0;
            this.keysMillis = keysNanos / 1_000_000.0;
            this.removeMillis = removeNanos / 1_000_000.0;
        }

        private boolean isValid() {
            return valid
                    && size == expectedEntries
                    && checksum == expectedChecksum
                    && finalSize == 0;
        }

        private void printRow() {
            System.out.printf(Locale.US,
                    "%-20s %10.3f %10.3f %11.3f %12.3f %,10d %,15d %10d  %s%n",
                    implementation, putMillis, getMillis, keysMillis, removeMillis,
                    size, checksum, finalSize, isValid() ? "OK" : "FAIL");
        }
    }
}
