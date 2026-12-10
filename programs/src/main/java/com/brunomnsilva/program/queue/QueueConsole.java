package com.brunomnsilva.program.queue;

import com.brunomnsilva.adt.queue.Queue;
import com.brunomnsilva.adt.queue.QueueArrayList;
import com.brunomnsilva.adt.queue.QueueCircularArray;
import com.brunomnsilva.adt.queue.QueueLinkedList;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Interactive console for experimenting with a {@link Queue}.
 *
 * <p>The program lets the user choose an implementation and then enqueue,
 * dequeue, inspect the front and clear elements. The current queue is
 * displayed after every operation using its {@code toString()} representation.</p>
 */
public class QueueConsole {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Queue<Integer> queue = chooseQueue(scanner);
            if (queue == null) {
                return;
            }
            run(scanner, queue);
        }
    }

    private static Queue<Integer> chooseQueue(Scanner scanner) {
        while (true) {
            System.out.println("Choose a Queue implementation:");
            System.out.println("  1) QueueArrayList");
            System.out.println("  2) QueueCircularArray");
            System.out.println("  3) QueueLinkedList");
            System.out.print("Choice [1]: ");
            System.out.flush();

            if (!scanner.hasNextLine()) {
                return null;
            }

            String choice = scanner.nextLine().trim();
            if (choice.isEmpty() || choice.equals("1")) {
                System.out.println("Using QueueArrayList.\n");
                return new QueueArrayList<>();
            }
            if (choice.equals("2")) {
                System.out.println("Using QueueCircularArray.\n");
                return new QueueCircularArray<>();
            }
            if (choice.equals("3")) {
                System.out.println("Using QueueLinkedList.\n");
                return new QueueLinkedList<>();
            }
            System.out.println("Invalid choice. Please enter 1, 2 or 3.\n");
        }
    }

    private static void run(Scanner scanner, Queue<Integer> queue) {
        while (true) {
            printState(queue);
            printMenu();

            System.out.print("Choice: ");
            System.out.flush();
            if (!scanner.hasNextLine()) {
                System.out.println();
                return;
            }

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    if (!enqueue(scanner, queue)) {
                        return;
                    }
                }
                case "2" -> dequeue(queue);
                case "3" -> front(queue);
                case "4" -> clear(queue);
                case "0" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Please enter 0, 1, 2, 3 or 4.");
            }
            System.out.println();
        }
    }

    private static boolean enqueue(Scanner scanner, Queue<Integer> queue) {
        Integer value = readInteger(scanner);
        if (value == null) {
            return false;
        }

        queue.enqueue(value);
        System.out.println("Enqueued " + value + ".");
        return true;
    }

    private static Integer readInteger(Scanner scanner) {
        while (true) {
            System.out.print("Value to enqueue: ");
            System.out.flush();
            if (!scanner.hasNextLine()) {
                return null;
            }

            String input = scanner.nextLine().trim();
            try {
                return Integer.valueOf(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter an integer.");
            }
        }
    }

    private static void dequeue(Queue<Integer> queue) {
        try {
            System.out.println("Dequeued " + queue.dequeue() + ".");
        } catch (NoSuchElementException e) {
            System.out.println("Cannot dequeue: the queue is empty.");
        }
    }

    private static void front(Queue<Integer> queue) {
        try {
            System.out.println("Front element: " + queue.front() + ".");
        } catch (NoSuchElementException e) {
            System.out.println("Cannot inspect the front: the queue is empty.");
        }
    }

    private static void clear(Queue<Integer> queue) {
        queue.clear();
        System.out.println("Queue cleared.");
    }

    private static void printState(Queue<Integer> queue) {
        System.out.println("Current queue (front first): " + queue);
        System.out.println("Size: " + queue.size());
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("1) Enqueue");
        System.out.println("2) Dequeue");
        System.out.println("3) Front");
        System.out.println("4) Clear");
        System.out.println("0) Exit");
    }
}
