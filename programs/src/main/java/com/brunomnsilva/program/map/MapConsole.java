package com.brunomnsilva.program.map;

import com.brunomnsilva.adt.map.Map;
import com.brunomnsilva.adt.map.MapArrayList;
import com.brunomnsilva.adt.map.MapBinarySearchTree;
import com.brunomnsilva.adt.map.MapHashTable;

import java.util.Scanner;

/**
 * Interactive console for experimenting with a {@link Map}.
 *
 * <p>The program lets the user choose an implementation and then put, get,
 * remove and inspect entries. The current map is displayed after every
 * operation using its {@code toString()} representation.</p>
 */
public class MapConsole {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Map<Integer, String> map = chooseMap(scanner);
            if (map == null) {
                return;
            }
            run(scanner, map);
        }
    }

    private static Map<Integer, String> chooseMap(Scanner scanner) {
        while (true) {
            System.out.println("Choose a Map implementation:");
            System.out.println("  1) MapArrayList");
            System.out.println("  2) MapHashTable");
            System.out.println("  3) MapBinarySearchTree");
            System.out.print("Choice [1]: ");
            System.out.flush();

            if (!scanner.hasNextLine()) {
                return null;
            }

            String choice = scanner.nextLine().trim();
            if (choice.isEmpty() || choice.equals("1")) {
                System.out.println("Using MapArrayList.\n");
                return new MapArrayList<>();
            }
            if (choice.equals("2")) {
                System.out.println("Using MapHashTable.\n");
                return new MapHashTable<>();
            }
            if (choice.equals("3")) {
                System.out.println("Using MapBinarySearchTree.\n");
                return new MapBinarySearchTree<>();
            }
            System.out.println("Invalid choice. Please enter 1, 2 or 3.\n");
        }
    }

    private static void run(Scanner scanner, Map<Integer, String> map) {
        while (true) {
            printState(map);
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
                    if (!put(scanner, map)) {
                        return;
                    }
                }
                case "2" -> {
                    if (!get(scanner, map)) {
                        return;
                    }
                }
                case "3" -> {
                    if (!remove(scanner, map)) {
                        return;
                    }
                }
                case "4" -> {
                    if (!containsKey(scanner, map)) {
                        return;
                    }
                }
                case "5" -> keys(map);
                case "6" -> values(map);
                case "7" -> clear(map);
                case "0" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Please enter 0, 1, 2, 3, 4, 5, 6 or 7.");
            }
            System.out.println();
        }
    }

    private static boolean put(Scanner scanner, Map<Integer, String> map) {
        Integer key = readInteger(scanner, "Key: ");
        if (key == null) {
            return false;
        }
        String value = readString(scanner, "Value: ");
        if (value == null) {
            return false;
        }

        String previous = map.put(key, value);
        if (previous == null) {
            System.out.println("Added mapping " + key + " -> " + value + ".");
        } else {
            System.out.println("Replaced mapping " + key + " -> " + previous
                    + " with " + key + " -> " + value + ".");
        }
        return true;
    }

    private static boolean get(Scanner scanner, Map<Integer, String> map) {
        Integer key = readInteger(scanner, "Key: ");
        if (key == null) {
            return false;
        }

        String value = map.get(key);
        if (value == null) {
            System.out.println("No mapping for key " + key + ".");
        } else {
            System.out.println("Key " + key + " -> " + value + ".");
        }
        return true;
    }

    private static boolean remove(Scanner scanner, Map<Integer, String> map) {
        Integer key = readInteger(scanner, "Key: ");
        if (key == null) {
            return false;
        }

        String value = map.remove(key);
        if (value == null) {
            System.out.println("No mapping for key " + key + ".");
        } else {
            System.out.println("Removed mapping " + key + " -> " + value + ".");
        }
        return true;
    }

    private static boolean containsKey(Scanner scanner, Map<Integer, String> map) {
        Integer key = readInteger(scanner, "Key: ");
        if (key == null) {
            return false;
        }

        if (map.containsKey(key)) {
            System.out.println("Key " + key + " is present.");
        } else {
            System.out.println("Key " + key + " is not present.");
        }
        return true;
    }

    private static void keys(Map<Integer, String> map) {
        System.out.println("Keys: " + map.keys());
    }

    private static void values(Map<Integer, String> map) {
        System.out.println("Values: " + map.values());
    }

    private static void clear(Map<Integer, String> map) {
        map.clear();
        System.out.println("Map cleared.");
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

    private static String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        System.out.flush();
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine().trim();
    }

    private static void printState(Map<Integer, String> map) {
        System.out.println("Current map: " + map);
        System.out.println("Size: " + map.size());
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("1) Put (add or replace)");
        System.out.println("2) Get");
        System.out.println("3) Remove");
        System.out.println("4) Contains key");
        System.out.println("5) Keys");
        System.out.println("6) Values");
        System.out.println("7) Clear");
        System.out.println("0) Exit");
    }
}
