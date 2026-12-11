# Abstract Data Types in Java

Teaching repository for an introductory course on abstract data types (ADTs).

An ADT describes *what* a collection does, independently of *how* it is implemented. This repository pairs each ADT contract (a Java interface) with one or more implementations backed by different data structures, so the same behavior can be compared across implementations.

ADT contracts and implementations live under `com.brunomnsilva.adt.*`; runnable programs live under `com.brunomnsilva.program.*`.

> [!NOTE]
> **Student practice:** the [student branch](https://github.com/brunomnsilva/AbstractDataTypesInJava/tree/student) contains the same contracts and tests with the implementation method bodies stubbed out.
>
> ```bash
> git clone -b student https://github.com/brunomnsilva/AbstractDataTypesInJava.git
> ```
>
> In an existing clone, run `git checkout student`. See [`STUDENT.md`](https://github.com/brunomnsilva/AbstractDataTypesInJava/blob/student/STUDENT.md) on that branch for the task list and IntelliJ IDEA instructions.

## Table of contents

- [Requirements](#requirements)
- [Using the library](#using-the-library)
- [Build, test and run](#build-test-and-run)
- [Project layout](#project-layout)
- [The Stack ADT](#the-stack-adt)
- [Stack implementations and complexity](#stack-implementations-and-complexity)
- [The Queue ADT](#the-queue-adt)
- [Queue implementations and complexity](#queue-implementations-and-complexity)
- [The List ADT](#the-list-adt)
- [List implementations and complexity](#list-implementations-and-complexity)
- [The Map ADT](#the-map-adt)
- [Map implementations and complexity](#map-implementations-and-complexity)
- [Tests](#tests)
- [Publishing](#publishing)
- [Roadmap](#roadmap)
- [License](#license)

## Requirements

- JDK 21
- Maven 3.9+ or the included Maven Wrapper

The build targets Java 21 through `maven.compiler.release` in the module POMs.

## Using the library

The ADT library is published as `com.brunomnsilva:adt` and requires Java 21. It has no runtime dependencies.

Maven:

```xml
<dependency>
    <groupId>com.brunomnsilva</groupId>
    <artifactId>adt</artifactId>
    <version>1.0.0</version>
</dependency>
```

Gradle:

```groovy
implementation("com.brunomnsilva:adt:1.0.0")
```

The published artifact contains only the `com.brunomnsilva.adt` library. The demos and consoles in the `programs` module are not published.

## Build, test and run

Using the Maven Wrapper:

```bash
./mvnw clean test
```

On Windows use `mvnw.cmd` instead of `./mvnw`, and `;` instead of `:` in classpaths.

Compile and run the Stack demo:

```bash
./mvnw compile
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.stack.StackDemo
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.stack.StackDemo 200000
```

`StackDemo` accepts an optional element count (default: 100,000). It prints a small LIFO example and then compares `StackArrayList` and `StackLinkedList` using push/pop timings, the stack size, the top value, a checksum and the final empty state. The demo also verifies that all elements are popped in LIFO order.

Timings are indicative only: they include JIT warm-up effects, boxing and memory-locality differences, and are not a rigorous benchmark.

Run the interactive console:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.stack.StackConsole
```

`StackConsole` lets you choose an implementation and then interactively push, pop, peek and clear elements. The current stack and its size are shown after every operation.

Run the queue demo:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.queue.QueueDemo
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.queue.QueueDemo 20000
```

`QueueDemo` accepts an optional element count (default: 10,000) and compares `QueueArrayList`, `QueueCircularArray` and `QueueLinkedList`. Timings are indicative; in particular, `QueueArrayList` shifts elements on every enqueue.

Run the interactive queue console:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.queue.QueueConsole
```

`QueueConsole` lets you choose an implementation and then enqueue, dequeue, inspect the front and clear elements. The current queue and its size are shown after every operation.

Run the list demo:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.list.ListDemo
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.list.ListDemo 20000
```

`ListDemo` accepts an optional element count (default: 10,000) and compares `ListArrayList` and `ListLinkedList`. It times appending, indexed access and removing from the front. Timings are indicative; in particular, `ListLinkedList` has to walk its nodes to reach an index.

Run the interactive list console:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.list.ListConsole
```

`ListConsole` lets you choose an implementation and then append, insert, read, replace, remove and clear elements by index. The current list and its size are shown after every operation.

Run the map demo:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.map.MapDemo
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.map.MapDemo 20000
```

`MapDemo` accepts an optional entry count (default: 10,000) and compares `MapArrayList`, `MapHashTable` and `MapBinarySearchTree`. It inserts, reads and removes the same shuffled keys in all three, which keeps the comparison fair and keeps the binary search tree from degenerating into a chain. It also prints the key order each implementation produces for the same insertion sequence.

Run the interactive map console:

```bash
java -cp adt/target/classes:programs/target/classes com.brunomnsilva.program.map.MapConsole
```

`MapConsole` lets you choose `MapArrayList`, `MapHashTable` or `MapBinarySearchTree`, and then put, get, remove, check whether a key is present, list the keys and values, and clear the map. The current map and its size are shown after every operation.

## Project layout

```text
LICENSE.txt                        MIT license
pom.xml                            aggregator for the multi-module build
adt/
├── pom.xml                        library artifact: com.brunomnsilva:adt
└── src/
    ├── main/java/com/brunomnsilva/adt/
    │   ├── stack/
    │   │   ├── Stack.java              ADT contract
    │   │   ├── StackArrayList.java     array-based implementation
    │   │   └── StackLinkedList.java    linked-node implementation
    │   ├── queue/
    │   │   ├── Queue.java              FIFO ADT contract
    │   │   ├── QueueArrayList.java     array implementation with head insertion
    │   │   ├── QueueCircularArray.java circular array implementation
    │   │   └── QueueLinkedList.java    doubly-linked list with sentinels
    │   ├── list/
    │   │   ├── List.java               index-based ADT contract
    │   │   ├── ListArrayList.java      array-based implementation
    │   │   └── ListLinkedList.java     doubly-linked list with sentinels
    │   └── map/
    │       ├── Map.java                key-value ADT contract
    │       ├── MapArrayList.java       array-based implementation
    │       ├── MapHashTable.java       hash table with separate chaining
    │       └── MapBinarySearchTree.java binary search tree implementation
    └── test/java/com/brunomnsilva/adt/
        ├── stack/
        │   ├── StackContractTest.java      shared behavioral tests
        │   ├── StackArrayListTest.java     runs the contract against the array implementation
        │   └── StackLinkedListTest.java    runs the contract against the linked implementation
        ├── queue/
        │   ├── QueueContractTest.java      shared behavioral tests
        │   ├── QueueArrayListTest.java     runs the contract against the head-insertion array
        │   ├── QueueCircularArrayTest.java runs the contract against the circular array
        │   └── QueueLinkedListTest.java    runs the contract against the linked list
        ├── list/
        │   ├── ListContractTest.java       shared behavioral tests
        │   ├── ListArrayListTest.java      runs the contract against the array implementation
        │   └── ListLinkedListTest.java     runs the contract against the linked implementation
        └── map/
            ├── MapContractTest.java            shared behavioral tests
            ├── MapArrayListTest.java           runs the contract against the array implementation
            ├── MapHashTableTest.java           runs the contract against the hash table
            └── MapBinarySearchTreeTest.java  runs the contract against the binary search tree

programs/
├── pom.xml                        runnable client programs; not published
└── src/main/java/com/brunomnsilva/program/
    ├── stack/
    │   ├── StackDemo.java          side-by-side comparison
    │   └── StackConsole.java       interactive console
    ├── queue/
    │   ├── QueueDemo.java          side-by-side comparison
    │   └── QueueConsole.java       interactive console
    ├── list/
    │   ├── ListDemo.java           side-by-side comparison
    │   └── ListConsole.java        interactive console
    └── map/
        ├── MapDemo.java            side-by-side comparison
        └── MapConsole.java         interactive console
```

## The Stack ADT

`com.brunomnsilva.adt.stack.Stack<E>` models a Last-In-First-Out (LIFO) collection.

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

## Stack implementations and complexity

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

Both implementations override `toString()` to display elements from top to bottom, for example `[3, 2, 1]`; an empty stack is shown as `[]`. This canonical representation is part of the `Stack` contract and is covered by the shared contract tests. It is intended for visualization and debugging, not as a serialization format.

## The Queue ADT

`com.brunomnsilva.adt.queue.Queue<E>` models a First-In-First-Out (FIFO) collection.

| Operation | Behavior |
| --- | --- |
| `enqueue(E element)` | Inserts an element at the rear of the queue. |
| `dequeue()` | Removes and returns the front element. |
| `front()` | Returns the front element without removing it. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Returns `true` when the queue contains no elements. |
| `clear()` | Removes all elements, leaving the queue empty. |

Contract details:

- Duplicate elements are allowed.
- `null` elements are rejected with `IllegalArgumentException`.
- `dequeue()` and `front()` throw `NoSuchElementException` when the queue is empty.
- The contract does not expose capacity or internal storage.

## Queue implementations and complexity

| Operation | `QueueArrayList` | `QueueCircularArray` | `QueueLinkedList` |
| --- | --- | --- | --- |
| `enqueue` | O(n) | O(1) amortized | O(1) |
| `dequeue`, `front` | O(1) amortized | O(1) amortized | O(1) |
| `size`, `isEmpty` | O(1) | O(1) | O(1) |
| `clear` | O(n) | O(n) | O(1) |
| Space | O(n), up to 2x capacity slack | O(n), up to 2x capacity slack | O(n), one node per element |

`QueueArrayList` inserts new elements at index 0 and removes from the end of the used range; enqueueing therefore shifts all existing elements. `QueueCircularArray` uses wrapping `head` and `tail` indices and compacts the elements into FIFO order when resizing. `QueueLinkedList` uses header and trailer sentinels, enqueueing before the trailer and dequeueing after the header.

All queue implementations override `toString()` to display elements from front to rear, for example `[1, 2, 3]`; an empty queue is shown as `[]`. This canonical representation is part of the `Queue` contract and is covered by the shared contract tests. It is intended for visualization and debugging, not as a serialization format.

## The List ADT

`com.brunomnsilva.adt.list.List<E>` models an ordered collection in which each element is identified by its index.

| Operation | Behavior |
| --- | --- |
| `add(E element)` | Appends an element at the end of the list. |
| `add(int index, E element)` | Inserts an element at the given index, shifting the following elements to the right. |
| `get(int index)` | Returns the element at the given index without removing it. |
| `set(int index, E element)` | Replaces the element at the given index and returns the previous one. |
| `remove(int index)` | Removes and returns the element at the given index, shifting the following elements to the left. |
| `size()` | Returns the number of elements. |
| `isEmpty()` | Returns `true` when the list contains no elements. |
| `clear()` | Removes all elements, leaving the list empty. |

Contract details:

- Elements are kept in insertion order; the first element has index 0.
- Duplicate elements are allowed.
- `null` elements are rejected with `IllegalArgumentException`.
- `add(int, E)` accepts indices from 0 to `size()`; the other indexed operations accept 0 to `size() - 1` and throw `IndexOutOfBoundsException` otherwise.
- Searching is deliberately not part of the contract: finding an element is client logic built on `get` and `size`.

## List implementations and complexity

| Operation | `ListArrayList` | `ListLinkedList` |
| --- | --- | --- |
| `add(E)` (append) | O(1) amortized | O(1) |
| `add(int, E)`, `remove(int)` | O(n) | O(n) to locate, O(1) to relink |
| `get`, `set` | O(1) | O(n) |
| `size`, `isEmpty` | O(1) | O(1) |
| `clear` | O(n) | O(1) |
| Space | O(n), up to 2x capacity slack | O(n), one node per element |

`ListArrayList` stores elements in a resizable array that follows the same growth and shrink policy as `StackArrayList`: capacity doubles when full and halves at 25% occupancy, never below the initial capacity. Inserting or removing at an arbitrary index shifts the affected part of the array, so only appending and indexed access are constant time.

`ListLinkedList` uses header and trailer sentinels. Appending inserts before the trailer in constant time, while any other index requires walking from the header, so indexed access is linear. Once a node has been located, inserting or removing it is constant time.

Both implementations override `toString()` to display elements from first to last, for example `[1, 2, 3]`; an empty list is shown as `[]`. This canonical representation is part of the `List` contract and is covered by the shared contract tests. It is intended for visualization and debugging, not as a serialization format.

## The Map ADT

`com.brunomnsilva.adt.map.Map<K, V>` models a collection of unique keys mapped to values.

| Operation | Behavior |
| --- | --- |
| `put(K key, V value)` | Associates a value with a key, replacing any previous value, and returns the previous value or `null`. |
| `get(K key)` | Returns the value associated with a key, or `null` when the key is absent. |
| `remove(K key)` | Removes the mapping and returns the previous value, or `null` when the key is absent. |
| `containsKey(K key)` | Returns `true` when the key is present. |
| `size()` | Returns the number of mappings. |
| `isEmpty()` | Returns `true` when the map contains no mappings. |
| `clear()` | Removes all mappings, leaving the map empty. |
| `keys()` | Returns a snapshot list of the keys, in an unspecified order. |
| `values()` | Returns a snapshot list of the values, aligned index by index with `keys()`. |

Contract details:

- Keys and values are never `null`; `null` is rejected with `IllegalArgumentException`.
- Because nothing can be stored as `null`, a `null` result from `get`, `remove` or `put` unambiguously means "absent" or "no previous value".
- `keys()` and `values()` return copies: later changes to the map are not reflected in them.
- The order of `keys()` and `values()` is unspecified and differs per implementation.
- Keys must provide `equals` and `hashCode` implementations that are consistent with each other: equal keys must have equal hash codes. These are preconditions; implementations do not validate them.
- `MapBinarySearchTree` additionally requires `Comparable` keys whose ordering is consistent with `equals`.

## Map implementations and complexity

| Operation | `MapArrayList` | `MapHashTable` | `MapBinarySearchTree` |
| --- | --- | --- | --- |
| `put`, `get`, `remove`, `containsKey` | O(n) | O(1) average, O(n) worst | O(h), O(n) worst |
| `keys`, `values` | O(n) | O(n + capacity) | O(n) |
| `size` | O(1) | O(1) | O(1) |
| `isEmpty` | O(1) | O(1) | O(1) |
| `clear` | O(n) | O(capacity) | O(1) |
| Space | O(n) | O(n + capacity) | O(n) |

`MapArrayList` stores key-value entries in a single resizable array and scans it with `equals`, so every operation is linear in the number of mappings. `keys()` naturally returns the keys in insertion order.

`MapHashTable` distributes entries over an array of buckets using `Math.floorMod(key.hashCode(), buckets.length)`, with separate chaining inside each bucket. The table doubles when the load factor exceeds 0.75, rehashing every entry. Average operations are constant time, but degrade to linear when many keys collide. `keys()` returns bucket order.

`MapBinarySearchTree` is an unbalanced binary search tree ordered by `compareTo`; its keys must be `Comparable` with an ordering consistent with `equals`. Lookups follow the tree from the root, costing O(h); a degenerate tree built from sorted keys degrades to O(n), which motivates balancing as a follow-up topic. Its in-order traversal returns the keys in ascending order — stronger than the contract requires. Removal copies the in-order successor into a node with two children and then deletes the successor from the right subtree. A `size` field is updated by `put`, `remove` and `clear`, so `size()` is O(1).

All three implementations override `toString()` to display the mappings, for example `{1=one, 2=two}`; an empty map is shown as `{}`. The entry order follows `keys()`, and this canonical representation is part of the `Map` contract and is covered by the shared contract tests. It is intended for visualization and debugging, not as a serialization format.

## Tests

The test suite is organized around the Stack, Queue, List and Map contracts:

- `StackContractTest` contains the Stack behavioral tests and is implementation-independent.
- `StackArrayListTest` and `StackLinkedListTest` run the same suite against each Stack implementation.
- `QueueContractTest` contains the Queue behavioral tests and is implementation-independent.
- `QueueArrayListTest`, `QueueCircularArrayTest` and `QueueLinkedListTest` run the Queue suite against each implementation.
- `QueueCircularArrayTest` also includes a wrap-around test that forces both `head` and `tail` to cross the array bounds.
- `ListContractTest` contains the List behavioral tests and is implementation-independent.
- `ListArrayListTest` and `ListLinkedListTest` run the List suite against each implementation.
- `MapContractTest` contains the Map behavioral tests and is implementation-independent.
- `MapArrayListTest`, `MapHashTableTest` and `MapBinarySearchTreeTest` run the Map suite against each implementation.
- `MapHashTableTest` adds collision, chain-removal and `Integer.MIN_VALUE` hash tests, and `MapBinarySearchTreeTest` adds the ascending-key test.
- Each contract suite also checks the canonical `toString()` representation, including the empty case and the representation after mutations.
- The randomized tests compare each implementation against a reference model from the JDK, using a fixed seed for reproducibility: `java.util.ArrayDeque` for Stack and Queue, `java.util.ArrayList` for List, and `java.util.HashMap` for Map.

Run all tests with:

```bash
./mvnw test
```

The contract tests use only the public `Stack`, `Queue`, `List` and `Map` interfaces, so they do not depend on internal arrays, nodes or capacity.

## Publishing

The library is published manually from the `adt` module:

```bash
./mvnw -pl adt clean deploy -Dgpg.keyname=<key>
```

This builds the main, sources and Javadoc jars, signs them, and uploads a validated bundle to the Maven Central Portal. With `central.autoPublish=false`, the release is completed manually in the portal.

Deployment requires:

- a `central` server entry in `~/.m2/settings.xml`
- a GPG key available to Maven
- `gpg.keyname` passed on the command line or defined in settings

For a local install without signing, use `./mvnw -pl adt install -Dgpg.skip=true`.

## Roadmap

The `Stack`, `Queue`, `List` and `Map` topics are complete, each with a contract, alternative implementations, shared behavioral tests, a comparison demo and an interactive console. The `Set` topic would be the natural next step, using the same structure.

## License

Released under the MIT License. See [LICENSE.txt](LICENSE.txt).
