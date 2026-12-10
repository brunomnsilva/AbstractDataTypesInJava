package com.brunomnsilva.program.list;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;
import com.brunomnsilva.adt.list.ListLinkedList;

import java.util.Scanner;

/**
 * Interactive console for experimenting with a {@link List}.
 *
 * <p>The program lets the user choose an implementation and then append,
 * insert, read, replace, remove and clear elements. The current list is
 * displayed after every operation using its {@code toString()} representation.</p>
 */
public class ListConsole {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            List<Integer> list = chooseList(scanner);
            if (list == null) {
                return;
            }
            run(scanner, list);
        }
    }

    private static List<Integer> chooseList(Scanner scanner) {
        while (true) {
            System.out.println("Choose a List implementation:");
            System.out.println("  1) ListArrayList");
            System.out.println("  2) ListLinkedList");
            System.out.print("Choice [1]: ");
            System.out.flush();

            if (!scanner.hasNextLine()) {
                return null;
            }

            String choice = scanner.nextLine().trim();
            if (choice.isEmpty() || choice.equals("1")) {
                System.out.println("Using ListArrayList.\n");
                return new ListArrayList<>();
            }
            if (choice.equals("2")) {
                System.out.println("Using ListLinkedList.\n");
                return new ListLinkedList<>();
            }
            System.out.println("Invalid choice. Please enter 1 or 2.\n");
        }
    }

    private static void run(Scanner scanner, List<Integer> list) {
        while (true) {
            printState(list);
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
                    if (!add(scanner, list)) {
                        return;
                    }
                }
                case "2" -> {
                    if (!insert(scanner, list)) {
                        return;
                    }
                }
                case "3" -> {
                    if (!get(scanner, list)) {
                        return;
                    }
                }
                case "4" -> {
                    if (!set(scanner, list)) {
                        return;
                    }
                }
                case "5" -> {
                    if (!remove(scanner, list)) {
                        return;
                    }
                }
                case "6" -> clear(list);
                case "0" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Please enter 0, 1, 2, 3, 4, 5 or 6.");
            }
            System.out.println();
        }
    }

    private static boolean add(Scanner scanner, List<Integer> list) {
        Integer value = readInteger(scanner, "Value to append: ");
        if (value == null) {
            return false;
        }

        list.add(value);
        System.out.println("Appended " + value + " at index " + (list.size() - 1) + ".");
        return true;
    }

    private static boolean insert(Scanner scanner, List<Integer> list) {
        Integer index = readInteger(scanner, "Index (0 to " + list.size() + "): ");
        if (index == null) {
            return false;
        }
        Integer value = readInteger(scanner, "Value to insert: ");
        if (value == null) {
            return false;
        }

        try {
            list.add(index, value);
            System.out.println("Inserted " + value + " at index " + index + ".");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        return true;
    }

    private static boolean get(Scanner scanner, List<Integer> list) {
        Integer index = readInteger(scanner, indexPrompt(list));
        if (index == null) {
            return false;
        }

        try {
            System.out.println("Element at index " + index + ": " + list.get(index) + ".");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        return true;
    }

    private static boolean set(Scanner scanner, List<Integer> list) {
        Integer index = readInteger(scanner, indexPrompt(list));
        if (index == null) {
            return false;
        }
        Integer value = readInteger(scanner, "New value: ");
        if (value == null) {
            return false;
        }

        try {
            Integer previous = list.set(index, value);
            System.out.println("Replaced " + previous + " with " + value + ".");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        return true;
    }

    private static boolean remove(Scanner scanner, List<Integer> list) {
        Integer index = readInteger(scanner, indexPrompt(list));
        if (index == null) {
            return false;
        }

        try {
            System.out.println("Removed " + list.remove(index) + ".");
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        return true;
    }

    private static void clear(List<Integer> list) {
        list.clear();
        System.out.println("List cleared.");
    }

    /**
     * Builds the index prompt for commands that require an existing element.
     */
    private static String indexPrompt(List<Integer> list) {
        if (list.isEmpty()) {
            return "Index (list is empty): ";
        }
        return "Index (0 to " + (list.size() - 1) + "): ";
    }

    private static Integer readInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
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

    private static void printState(List<Integer> list) {
        System.out.println("Current list (index 0 first): " + list);
        System.out.println("Size: " + list.size());
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("1) Append at end");
        System.out.println("2) Insert at index");
        System.out.println("3) Get");
        System.out.println("4) Set");
        System.out.println("5) Remove at index");
        System.out.println("6) Clear");
        System.out.println("0) Exit");
    }
}
