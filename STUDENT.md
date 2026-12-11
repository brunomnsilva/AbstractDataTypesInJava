# Student exercises

Implement the public methods in the ten classes under
`adt/src/main/java/com/brunomnsilva/adt/`.

The interfaces in the same packages define the contracts, and the tests under
`adt/src/test/java` are the specification. Do not change the interfaces or the
tests.

The fields, constructors, nested representation classes and `toString()` are
provided. Add private helper methods as you need them.

## Classes

| ADT | Classes |
| --- | --- |
| Stack | `StackArrayList`, `StackLinkedList` |
| Queue | `QueueArrayList`, `QueueCircularArray`, `QueueLinkedList` |
| List | `ListArrayList`, `ListLinkedList` |
| Map | `MapArrayList`, `MapHashTable`, `MapBinarySearchTree` |

Suggested order: Stack → Queue → List → Map.

## Running the tests

```bash
./mvnw test
```

The first run will fail with `UnsupportedOperationException` for the methods
that are still stubs. That is expected. Run the tests again as you implement
each class.

## IntelliJ IDEA

1. Open the **root** `pom.xml` as a Maven project.
2. Set the project SDK to **JDK 21**.
3. Let IntelliJ import the `adt` and `programs` modules.
4. Run tests from the gutter, or use the Maven tool window.

The `programs` module contains demos and consoles. They compile immediately but
only produce useful output as you implement the operations.
