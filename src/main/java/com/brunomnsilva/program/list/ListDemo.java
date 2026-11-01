package com.brunomnsilva.program.list;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;
import com.brunomnsilva.adt.list.ListLinkedList;

import java.util.Locale;

/**
 * Compares the two {@link List} implementations side by side.
 *
 * <p>Usage: {@code ListDemo [numberOfElements]}. The default number of
 * elements is 10,000.</p>
 */
public class ListDemo {

    private static final int DEFAULT_ELEMENTS = 10_000;

    public static void main(String[] args) {
        int numberOfElements;
        try {
            numberOfElements = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_ELEMENTS;
        } catch (NumberFormatException e) {
            printUsage();
            return;
        }

        if (numberOfElements <= 0) {
            printUsage();
            return;
        }

        demonstrateIndexing();

        // Warm up the JIT so the measured runs are a little more comparable.
        measure("ListArrayList", new ListArrayList<>(), numberOfElements);
        measure("ListLinkedList", new ListLinkedList<>(), numberOfElements);

        Measurement arrayList = measure("ListArrayList", new ListArrayList<>(), numberOfElements);
        Measurement linkedList = measure("ListLinkedList", new ListLinkedList<>(), numberOfElements);

        printComparison(numberOfElements, arrayList, linkedList);
    }

    private static void demonstrateIndexing() {
        List<Integer> list = new ListArrayList<>();
        for (int i = 1; i <= 4; i++) {
            list.add(i * 10);
        }

        list.add(1, 15);
        int removed = list.remove(2);

        System.out.println("Indexing check (append 10, 20, 30, 40; insert 15 at index 1; "
                + "remove index 2 -> " + removed + "): " + list);
    }

    private static Measurement measure(String name, List<Integer> list, int numberOfElements) {
        long appendStart = System.nanoTime();
        for (int i = 1; i <= numberOfElements; i++) {
            list.add(i);
        }
        long appendNanos = System.nanoTime() - appendStart;

        boolean orderValid = true;
        long checksum = 0;
        long getStart = System.nanoTime();
        for (int i = 0; i < numberOfElements; i++) {
            int value = list.get(i);
            checksum += value;
            if (value != i + 1) {
                orderValid = false;
            }
        }
        long getNanos = System.nanoTime() - getStart;

        int sizeAfterAppend = list.size();
        int expected = 1;
        long removeStart = System.nanoTime();
        while (!list.isEmpty()) {
            int value = list.remove(0);
            if (value != expected) {
                orderValid = false;
            }
            expected++;
        }
        long removeNanos = System.nanoTime() - removeStart;

        return new Measurement(name, numberOfElements, sizeAfterAppend, checksum,
                orderValid, list.size(), appendNanos, getNanos, removeNanos);
    }

    private static void printComparison(int numberOfElements, Measurement first, Measurement second) {
        System.out.printf(Locale.US,
                "%nComparison for %,d elements (second run; timings are indicative only)%n",
                numberOfElements);
        System.out.printf(Locale.US,
                "%-20s %12s %12s %17s %12s %15s %10s  %s%n",
                "Implementation", "Append (ms)", "Get (ms)", "Remove front (ms)", "Size",
                "Checksum", "Final size", "Status");
        first.printRow();
        second.printRow();
        System.out.printf(Locale.US, "Expected checksum: %,d%n", expectedChecksumFor(numberOfElements));
    }

    private static long expectedChecksumFor(int numberOfElements) {
        return (long) numberOfElements * (numberOfElements + 1L) / 2;
    }

    private static void printUsage() {
        System.out.println("Usage: ListDemo [numberOfElements]");
        System.out.println("  numberOfElements must be a positive integer (default: "
                + DEFAULT_ELEMENTS + ").");
    }

    private static final class Measurement {
        private final String implementation;
        private final int expectedElements;
        private final int sizeAfterAppend;
        private final long checksum;
        private final long expectedChecksum;
        private final int finalSize;
        private final boolean orderValid;
        private final double appendMillis;
        private final double getMillis;
        private final double removeMillis;

        private Measurement(String implementation, int expectedElements, int sizeAfterAppend,
                            long checksum, boolean orderValid, int finalSize,
                            long appendNanos, long getNanos, long removeNanos) {
            this.implementation = implementation;
            this.expectedElements = expectedElements;
            this.sizeAfterAppend = sizeAfterAppend;
            this.checksum = checksum;
            this.expectedChecksum = expectedChecksumFor(expectedElements);
            this.finalSize = finalSize;
            this.orderValid = orderValid;
            this.appendMillis = appendNanos / 1_000_000.0;
            this.getMillis = getNanos / 1_000_000.0;
            this.removeMillis = removeNanos / 1_000_000.0;
        }

        private boolean isValid() {
            return sizeAfterAppend == expectedElements
                    && orderValid
                    && checksum == expectedChecksum
                    && finalSize == 0;
        }

        private void printRow() {
            System.out.printf(Locale.US,
                    "%-20s %12.3f %12.3f %17.3f %,12d %,15d %10d  %s%n",
                    implementation, appendMillis, getMillis, removeMillis, sizeAfterAppend,
                    checksum, finalSize, isValid() ? "OK" : "FAIL");
        }
    }
}
