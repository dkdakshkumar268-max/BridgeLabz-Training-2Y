Problem 1: Understanding Recursion Mechanics
=============================================

Directory Structure:
project/
├── src/
│   ├── main.java (100 KB)
│   └── utils.java (50 KB)
├── docs/
│   ├── readme.txt (10 KB)
│   └── guides/
│       └── setup.pdf (200 KB)
└── config.xml (20 KB)

Answers:

(a) Recursive Function Structure (Pseudocode):
    function calculateSize(node):
        // Base Case: leaf node is a file
        if node.isFile():
            return node.size
        // Recursive Case: node is a directory
        total = 0
        for each child in node.children:
            total = total + calculateSize(child)
        return total

(b) Call Stack Trace on the Sample Directory Structure:
    1. Push calculateSize(project/)
    2.   Push calculateSize(src/)
    3.     Push calculateSize(main.java) -> returns 100 KB (Base Case)
    4.     Push calculateSize(utils.java) -> returns 50 KB (Base Case)
    5.   Pop calculateSize(src/) -> returns 100 + 50 = 150 KB
    6.   Push calculateSize(docs/)
    7.     Push calculateSize(readme.txt) -> returns 10 KB (Base Case)
    8.     Push calculateSize(guides/)
    9.       Push calculateSize(setup.pdf) -> returns 200 KB (Base Case)
   10.     Pop calculateSize(guides/) -> returns 200 KB
   11.   Pop calculateSize(docs/) -> returns 10 + 200 = 210 KB
   12.   Push calculateSize(config.xml) -> returns 20 KB (Base Case)
   13. Pop calculateSize(project/) -> returns 150 + 210 + 20 = 380 KB

(c) Time Complexity:
    O(F + D), where F is the number of files and D is the number of directories.
    Every file and directory is visited exactly once.

(d) Iterative Approach & Comparison:
    - Yes, it can be solved iteratively using an explicit Stack (DFS) or Queue (BFS).
    - Recursive: cleaner and matches the natural tree structure, but risks
      StackOverflowError on very deep directory hierarchies.
    - Iterative: avoids call stack overflow and uses heap memory for the explicit
      stack/queue, though slightly more verbose.

(e) Symbolic Link Cycle Handling:
    - Without cycle detection, a symlink pointing to an ancestor directory causes
      infinite recursion and a StackOverflowError.
    - Fix: Maintain a `visited` Set of canonical directory references/paths and
      add a base case: `if visited.contains(node): return 0`.
