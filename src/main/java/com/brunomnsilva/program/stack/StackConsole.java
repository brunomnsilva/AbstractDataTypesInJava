package com.brunomnsilva.program.stack;

import com.brunomnsilva.adt.stack.Stack;
import com.brunomnsilva.adt.stack.StackArrayList;
import com.brunomnsilva.adt.stack.StackLinkedList;

import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Interactive console for experimenting with a {@link Stack}.
 *
 * <p>The program lets the user choose an implementation and then push,
 * pop, peek and clear elements. The current stack is displayed after
 * every operation using its {@code toString()} representation.</p>
 */
public class StackConsole {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Stack<Integer> stack = chooseStack(scanner);
            if (stack == null) {
                return;
            }
            run(scanner, stack);
        }
    }

    private static Stack<Integer> chooseStack(Scanner scanner) {
        while (true) {
            System.out.println("Choose a Stack implementation:");
            System.out.println("  1) StackArrayList");
            System.out.println("  2) StackLinkedList");
            System.out.print("Choice [1]: ");
            System.out.flush();

            if (!scanner.hasNextLine()) {
                return null;
            }

            String choice = scanner.nextLine().trim();
            if (choice.isEmpty() || choice.equals("1")) {
                System.out.println("Using StackArrayList.\n");
                return new StackArrayList<>();
            }
            if (choice.equals("2")) {
                System.out.println("Using StackLinkedList.\n");
                return new StackLinkedList<>();
            }
            System.out.println("Invalid choice. Please enter 1 or 2.\n");
        }
    }

    private static void run(Scanner scanner, Stack<Integer> stack) {
        while (true) {
            printState(stack);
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
                    if (!push(scanner, stack)) {
                        return;
                    }
                }
                case "2" -> pop(stack);
                case "3" -> peek(stack);
                case "4" -> clear(stack);
                case "0" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Please enter 0, 1, 2, 3 or 4.");
            }
            System.out.println();
        }
    }

    private static boolean push(Scanner scanner, Stack<Integer> stack) {
        Integer value = readInteger(scanner);
        if (value == null) {
            return false;
        }

        stack.push(value);
        System.out.println("Pushed " + value + ".");
        return true;
    }

    private static Integer readInteger(Scanner scanner) {
        while (true) {
            System.out.print("Value to push: ");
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

    private static void pop(Stack<Integer> stack) {
        try {
            System.out.println("Popped " + stack.pop() + ".");
        } catch (NoSuchElementException e) {
            System.out.println("Cannot pop: the stack is empty.");
        }
    }

    private static void peek(Stack<Integer> stack) {
        try {
            System.out.println("Top element: " + stack.peek() + ".");
        } catch (NoSuchElementException e) {
            System.out.println("Cannot peek: the stack is empty.");
        }
    }

    private static void clear(Stack<Integer> stack) {
        stack.clear();
        System.out.println("Stack cleared.");
    }

    private static void printState(Stack<Integer> stack) {
        System.out.println("Current stack (top first): " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("1) Push");
        System.out.println("2) Pop");
        System.out.println("3) Peek");
        System.out.println("4) Clear");
        System.out.println("0) Exit");
    }
}
