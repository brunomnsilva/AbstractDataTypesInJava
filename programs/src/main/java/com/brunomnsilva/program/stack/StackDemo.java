package com.brunomnsilva.program.stack;

import com.brunomnsilva.adt.stack.Stack;
import com.brunomnsilva.adt.stack.StackArrayList;
import com.brunomnsilva.adt.stack.StackLinkedList;

import java.util.Locale;

/**
 * Compares the two {@link Stack} implementations side by side.
 *
 * <p>Usage: {@code StackDemo [numberOfElements]}. The default number of
 * elements is 100,000.</p>
 */
public class StackDemo {

    private static final int DEFAULT_ELEMENTS = 100_000;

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

        demonstrateLifo();

        // Warm up the JIT so the measured runs are a little more comparable.
        measure("StackArrayList", new StackArrayList<>(), numberOfElements);
        measure("StackLinkedList", new StackLinkedList<>(), numberOfElements);

        Measurement arrayList = measure("StackArrayList", new StackArrayList<>(), numberOfElements);
        Measurement linkedList = measure("StackLinkedList", new StackLinkedList<>(), numberOfElements);

        printComparison(numberOfElements, arrayList, linkedList);
    }

    private static void demonstrateLifo() {
        Stack<Integer> stack = new StackArrayList<>();
        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }

        System.out.print("LIFO check (push 1..5, pop 3): ");
        for (int i = 0; i < 3; i++) {
            System.out.print(stack.pop());
            if (i < 2) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    private static Measurement measure(String name, Stack<Integer> stack, int numberOfElements) {
        long pushStart = System.nanoTime();
        for (int i = 1; i <= numberOfElements; i++) {
            stack.push(i);
        }
        long pushNanos = System.nanoTime() - pushStart;

        int sizeAfterPush = stack.size();
        int top = stack.peek();

        boolean lifoOrderValid = true;
        int expected = numberOfElements;
        long checksum = 0;
        long popStart = System.nanoTime();
        while (!stack.isEmpty()) {
            int value = stack.pop();
            checksum += value;
            if (value != expected) {
                lifoOrderValid = false;
            }
            expected--;
        }
        long popNanos = System.nanoTime() - popStart;

        return new Measurement(name, numberOfElements, sizeAfterPush, top, lifoOrderValid,
                checksum, stack.size(), pushNanos, popNanos);
    }

    private static void printComparison(int numberOfElements, Measurement first, Measurement second) {
        System.out.printf(Locale.US,
                "%nComparison for %,d elements (second run; timings are indicative only)%n",
                numberOfElements);
        System.out.printf(Locale.US,
                "%-20s %10s %10s %12s %12s %15s %10s  %s%n",
                "Implementation", "Push (ms)", "Pop (ms)", "Size", "Top", "Checksum", "Final size", "Status");
        first.printRow();
        second.printRow();
        System.out.printf(Locale.US, "Expected checksum: %,d%n", expectedChecksumFor(numberOfElements));
    }

    private static long expectedChecksumFor(int numberOfElements) {
        return (long) numberOfElements * (numberOfElements + 1L) / 2;
    }

    private static void printUsage() {
        System.out.println("Usage: StackDemo [numberOfElements]");
        System.out.println("  numberOfElements must be a positive integer (default: "
                + DEFAULT_ELEMENTS + ").");
    }

    private static final class Measurement {
        private final String implementation;
        private final int expectedTop;
        private final int sizeAfterPush;
        private final int top;
        private final boolean lifoOrderValid;
        private final long checksum;
        private final long expectedChecksum;
        private final int finalSize;
        private final double pushMillis;
        private final double popMillis;

        private Measurement(String implementation, int expectedTop, int sizeAfterPush, int top,
                            boolean lifoOrderValid, long checksum, int finalSize,
                            long pushNanos, long popNanos) {
            this.implementation = implementation;
            this.expectedTop = expectedTop;
            this.sizeAfterPush = sizeAfterPush;
            this.top = top;
            this.lifoOrderValid = lifoOrderValid;
            this.checksum = checksum;
            this.expectedChecksum = expectedChecksumFor(expectedTop);
            this.finalSize = finalSize;
            this.pushMillis = pushNanos / 1_000_000.0;
            this.popMillis = popNanos / 1_000_000.0;
        }

        private boolean isValid() {
            return sizeAfterPush == expectedTop
                    && top == expectedTop
                    && lifoOrderValid
                    && checksum == expectedChecksum
                    && finalSize == 0;
        }

        private void printRow() {
            System.out.printf(Locale.US,
                    "%-20s %10.3f %10.3f %,12d %,12d %,15d %10d  %s%n",
                    implementation, pushMillis, popMillis, sizeAfterPush, top, checksum, finalSize,
                    isValid() ? "OK" : "FAIL");
        }
    }
}
