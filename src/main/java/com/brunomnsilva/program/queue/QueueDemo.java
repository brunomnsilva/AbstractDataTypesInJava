package com.brunomnsilva.program.queue;

import com.brunomnsilva.adt.queue.Queue;
import com.brunomnsilva.adt.queue.QueueArrayList;
import com.brunomnsilva.adt.queue.QueueCircularArray;
import com.brunomnsilva.adt.queue.QueueLinkedList;

import java.util.Locale;

/**
 * Compares the three {@link Queue} implementations side by side.
 *
 * <p>Usage: {@code QueueDemo [numberOfElements]}. The default number of
 * elements is 10,000.</p>
 */
public class QueueDemo {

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

        demonstrateFifo();

        // Warm up the JIT so the measured runs are a little more comparable.
        measure("QueueArrayList", new QueueArrayList<>(), numberOfElements);
        measure("QueueCircularArray", new QueueCircularArray<>(), numberOfElements);
        measure("QueueLinkedList", new QueueLinkedList<>(), numberOfElements);

        Measurement arrayList = measure("QueueArrayList", new QueueArrayList<>(), numberOfElements);
        Measurement circularArray = measure("QueueCircularArray", new QueueCircularArray<>(), numberOfElements);
        Measurement linkedList = measure("QueueLinkedList", new QueueLinkedList<>(), numberOfElements);

        printComparison(numberOfElements, arrayList, circularArray, linkedList);
    }

    private static void demonstrateFifo() {
        Queue<Integer> queue = new QueueArrayList<>();
        for (int i = 1; i <= 5; i++) {
            queue.enqueue(i);
        }

        System.out.print("FIFO check (enqueue 1..5, dequeue 3): ");
        for (int i = 0; i < 3; i++) {
            System.out.print(queue.dequeue());
            if (i < 2) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    private static Measurement measure(String name, Queue<Integer> queue, int numberOfElements) {
        long enqueueStart = System.nanoTime();
        for (int i = 1; i <= numberOfElements; i++) {
            queue.enqueue(i);
        }
        long enqueueNanos = System.nanoTime() - enqueueStart;

        int sizeAfterEnqueue = queue.size();
        int front = queue.front();

        boolean fifoOrderValid = true;
        int expected = 1;
        long checksum = 0;
        long dequeueStart = System.nanoTime();
        while (!queue.isEmpty()) {
            int value = queue.dequeue();
            checksum += value;
            if (value != expected) {
                fifoOrderValid = false;
            }
            expected++;
        }
        long dequeueNanos = System.nanoTime() - dequeueStart;

        return new Measurement(name, numberOfElements, sizeAfterEnqueue, front,
                fifoOrderValid, checksum, queue.size(), enqueueNanos, dequeueNanos);
    }

    private static void printComparison(int numberOfElements, Measurement first,
                                        Measurement second, Measurement third) {
        System.out.printf(Locale.US,
                "%nComparison for %,d elements (second run; timings are indicative only)%n",
                numberOfElements);
        System.out.printf(Locale.US,
                "%-20s %12s %12s %12s %10s %15s %10s  %s%n",
                "Implementation", "Enqueue (ms)", "Dequeue (ms)", "Size", "Front", "Checksum", "Final size", "Status");
        first.printRow();
        second.printRow();
        third.printRow();
        System.out.printf(Locale.US, "Expected checksum: %,d%n", expectedChecksumFor(numberOfElements));
    }

    private static long expectedChecksumFor(int numberOfElements) {
        return (long) numberOfElements * (numberOfElements + 1L) / 2;
    }

    private static void printUsage() {
        System.out.println("Usage: QueueDemo [numberOfElements]");
        System.out.println("  numberOfElements must be a positive integer (default: "
                + DEFAULT_ELEMENTS + ").");
    }

    private static final class Measurement {
        private final String implementation;
        private final int expectedElements;
        private final int sizeAfterEnqueue;
        private final int front;
        private final boolean fifoOrderValid;
        private final long checksum;
        private final long expectedChecksum;
        private final int finalSize;
        private final double enqueueMillis;
        private final double dequeueMillis;

        private Measurement(String implementation, int expectedElements, int sizeAfterEnqueue,
                            int front, boolean fifoOrderValid, long checksum, int finalSize,
                            long enqueueNanos, long dequeueNanos) {
            this.implementation = implementation;
            this.expectedElements = expectedElements;
            this.sizeAfterEnqueue = sizeAfterEnqueue;
            this.front = front;
            this.fifoOrderValid = fifoOrderValid;
            this.checksum = checksum;
            this.expectedChecksum = expectedChecksumFor(expectedElements);
            this.finalSize = finalSize;
            this.enqueueMillis = enqueueNanos / 1_000_000.0;
            this.dequeueMillis = dequeueNanos / 1_000_000.0;
        }

        private boolean isValid() {
            return sizeAfterEnqueue == expectedElements
                    && front == 1
                    && fifoOrderValid
                    && checksum == expectedChecksum
                    && finalSize == 0;
        }

        private void printRow() {
            System.out.printf(Locale.US,
                    "%-20s %12.3f %12.3f %,12d %,10d %,15d %10d  %s%n",
                    implementation, enqueueMillis, dequeueMillis, sizeAfterEnqueue, front,
                    checksum, finalSize, isValid() ? "OK" : "FAIL");
        }
    }
}
