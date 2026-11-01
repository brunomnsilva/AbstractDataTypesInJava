# Abstract Data Types in Java

Teaching repository for an introductory course on abstract data types (ADTs).

An ADT describes *what* a collection does, independently of *how* it is implemented. This repository pairs each ADT contract (a Java interface) with one or more implementations backed by different data structures, so the same behavior can be compared across implementations.

## Requirements

- JDK 21
- Maven 3.9+ or the included Maven Wrapper

The build targets Java 21 through `maven.compiler.release` in `pom.xml`.

## Build, test and run

Using the Maven Wrapper:

```bash
./mvnw clean test
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

Compile and run the Stack demo:

```bash
./mvnw compile
java -cp target/classes com.brunomnsilva.stack.StackDemo
java -cp target/classes com.brunomnsilva.stack.StackDemo 200000
```

`StackDemo` accepts an optional element count (default: 100,000). It prints a small LIFO example and then compares `StackArrayList` and `StackLinkedList` using push/pop timings, the stack size, the top value, a checksum and the final empty state. The demo also verifies that all elements are popped in LIFO order.

Timings are indicative only: they include JIT warm-up effects, boxing and memory-locality differences, and are not a rigorous benchmark.

Run the interactive console:

```bash
java -cp target/classes com.brunomnsilva.stack.StackConsole
```

`StackConsole` lets you choose an implementation and then interactively push, pop, peek and clear elements. The current stack and its size are shown after every operation.

## Project layout

```text
src/main/java/com/brunomnsilva/
├── stack/
│   ├── Stack.java              ADT contract
│   ├── StackArrayList.java     array-based implementation
│   ├── StackLinkedList.java    linked-node implementation
│   ├── StackDemo.java          side-by-side comparison
│   └── StackConsole.java       interactive console
├── queue/
│   ├── Queue.java              FIFO ADT contract
│   ├── QueueArrayList.java     array implementation with head insertion
│   ├── QueueCircularArray.java circular array implementation
│   └── QueueLinkedList.java    doubly-linked list with sentinels
├── list/
│   └── List.java               placeholder for a future topic
└── map/
    └── Map.java                placeholder for a future topic

src/test/java/com/brunomnsilva/stack/
├── StackContractTest.java      shared behavioral tests
├── StackArrayListTest.java     runs the contract against the array implementation
└── StackLinkedListTest.java    runs the contract against the linked implementation

src/test/java/com/brunomnsilva/queue/
├── QueueContractTest.java      shared behavioral tests
├── QueueArrayListTest.java     runs the contract against the head-insertion array
├── QueueCircularArrayTest.java runs the contract against the circular array
└── QueueLinkedListTest.java    runs the contract against the linked list
```

## The Stack ADT

`com.brunomnsilva.stack.Stack<E>` models a Last-In-First-Out (LIFO) collection.

| Operation | Behavior |
| --- | --- |
| `push(E element)` | Inserts an element at the top of the stack. |
| `pop()` | Removes and returns the top element. |
| `peek()` | Returns the top element without removing it. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Returns `true` when the stack contains no elements. |
| `clear()` | Removes all elements, leaving the stack empty. |

Contract details:

- Duplicate elements are allowed.
- `null` elements are rejected with `IllegalArgumentException`.
- `pop()` and `peek()` throw `NoSuchElementException` when the stack is empty.
- The contract does not expose capacity or internal storage.

## Implementations and complexity

| Operation | `StackArrayList` | `StackLinkedList` |
| --- | --- | --- |
| `push` | O(1) amortized | O(1) |
| `pop` | O(1) amortized | O(1) |
| `peek` | O(1) | O(1) |
| `size`, `isEmpty` | O(1) | O(1) |
| `clear` | O(n) | O(1) |
| Space | O(n), with up to 2x capacity slack | O(n), with one node per element |

`StackArrayList` stores elements in a resizable array. The array starts with capacity 100 and doubles when full, which gives amortized constant-time pushes. After a pop, if the array is at most 25% occupied, its capacity is halved, but never below the initial capacity. `clear()` nulls the used slots so that removed elements can be garbage-collected, then shrinks the array back to the initial capacity.

`StackLinkedList` stores one node per element, with each node referencing the element below it. Pushing and popping only update the head reference, so no resizing is required. `clear()` simply drops the head reference and lets the garbage collector reclaim the chain.

Both implementations override `toString()` to display elements from top to bottom, for example `[3, 2, 1]`; an empty stack is shown as `[]`. This is a convenience for visualization and debugging, not part of the `Stack` contract.

## Tests

The test suite is organized around the Stack contract:

- `StackContractTest` contains the behavioral tests and is implementation-independent.
- `StackArrayListTest` and `StackLinkedListTest` run the same suite against each implementation.
- The randomized test compares both implementations against `java.util.ArrayDeque` as a reference model, using a fixed seed for reproducibility.

Run all tests with:

```bash
./mvnw test
```

The tests use only the public `Stack` contract, so they do not depend on internal arrays, nodes or capacity.

## Roadmap

The `Queue` contract and three implementations are now in place: a head-insertion array, a circular array and a doubly-linked list with sentinels, all covered by the shared contract tests. A queue demo and the `List` and `Map` topics will follow, using the same structure: contract, alternative implementations, shared behavioral tests and a comparison demo.
