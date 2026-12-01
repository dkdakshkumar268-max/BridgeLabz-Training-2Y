# Smart Library Management System

DSA Practical Assignment (Post-Midterm) implemented in Java.

## Project Structure

```
src/
├── book/
│   └── Book.java                 # Book data model
├── node/
│   └── BookNode.java             # Singly Linked List & Stack node
├── historynode/
│   └── HistoryNode.java          # Doubly Linked List node
├── library/
│   ├── LibraryCatalog.java       # Task 1 (SLL deduplication) & Task 2 (Recursive search)
│   ├── ReadingHistory.java       # Task 3 (Doubly Linked List browsing history)
│   ├── ReturnStack.java          # Task 4 (Linked List Stack drop-box)
│   └── ReservationQueue.java     # Task 5 (Linked List Queue waitlist)
└── Main.java                     # Driver running all 5 modules
```

## Modules Implemented

1. **Task 1 — Singly Linked List (`LibraryCatalog.removeDuplicates`)**: Removes duplicate books from a sorted SLL in-place using $O(1)$ auxiliary space.
2. **Task 2 — Recursion (`LibraryCatalog.searchByTitleRecursive`)**: Recursively searches the catalog by partial title (case-insensitive) and returns the total match count.
3. **Task 3 — Doubly Linked List (`ReadingHistory`)**: Tracks browsing history with $O(1)$ append (`addHistory`), ID-based deletion (`removeHistory`), and forward/backward traversal (`displayForward`, `displayBackward`).
4. **Task 4 — Stack (`ReturnStack`)**: LIFO book return drop-box supporting $O(1)$ `returnBook`, `processReturn`, and `peekTopReturn` without `java.util.Stack`.
5. **Task 5 — Queue (`ReservationQueue`)**: FIFO reservation waitlist supporting $O(1)$ `joinWaitlist`, `allocateBook`, and `displayWaitlist` without `java.util.Queue`.

## How to Compile & Run

```bash
javac -d out src/book/*.java src/node/*.java src/historynode/*.java src/library/*.java src/Main.java
java -cp out Main
```
