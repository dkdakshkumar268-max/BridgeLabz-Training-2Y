import java.util.*;

/**
 * Problem 1: Understanding Recursion Mechanics
 * Helper utilities and data structures for simulating a cloud storage
 * directory tree, calculating total size recursively and iteratively,
 * tracing the call stack, and handling symbolic link cycles.
 */
public class Utils {

    public static class FSNode {
        public final String name;
        public final boolean isDirectory;
        public final int sizeKB;
        public final List<FSNode> children;
        public FSNode symlinkTarget; // non-null if this node is a symbolic link

        // File constructor
        public FSNode(String name, int sizeKB) {
            this.name = name;
            this.isDirectory = false;
            this.sizeKB = sizeKB;
            this.children = Collections.emptyList();
            this.symlinkTarget = null;
        }

        // Directory constructor
        public FSNode(String name) {
            this.name = name;
            this.isDirectory = true;
            this.sizeKB = 0;
            this.children = new ArrayList<>();
            this.symlinkTarget = null;
        }

        public void addChild(FSNode child) {
            if (!isDirectory) {
                throw new IllegalStateException("Cannot add child to a file: " + name);
            }
            children.add(child);
        }

        public static FSNode createSymlink(String name, FSNode target) {
            FSNode link = new FSNode(name);
            link.symlinkTarget = target;
            return link;
        }
    }

    /**
     * Builds the exact directory structure from Problem 1:
     * project/
     * ├── src/
     * │   ├── main.java (100 KB)
     * │   └── utils.java (50 KB)
     * ├── docs/
     * │   ├── readme.txt (10 KB)
     * │   └── guides/
     * │       └── setup.pdf (200 KB)
     * └── config.xml (20 KB)
     */
    public static FSNode buildSampleProjectTree() {
        FSNode project = new FSNode("project");

        FSNode src = new FSNode("src");
        src.addChild(new FSNode("main.java", 100));
        src.addChild(new FSNode("utils.java", 50));

        FSNode docs = new FSNode("docs");
        docs.addChild(new FSNode("readme.txt", 10));

        FSNode guides = new FSNode("guides");
        guides.addChild(new FSNode("setup.pdf", 200));
        docs.addChild(guides);

        project.addChild(src);
        project.addChild(docs);
        project.addChild(new FSNode("config.xml", 20));

        return project;
    }

    /**
     * Question (a) & (b): Recursive size calculation with call stack tracing
     * and cycle detection (Question e).
     */
    public static int calculateSizeRecursive(FSNode node, Set<FSNode> visited, int depth, boolean trace) {
        String indent = "  ".repeat(depth);

        // Handle symbolic link
        FSNode target = (node.symlinkTarget != null) ? node.symlinkTarget : node;

        // Cycle detection (modified base case for Question e)
        if (visited.contains(target)) {
            if (trace) {
                System.out.println(indent + "-> [CYCLE DETECTED] Skipping already visited: " + node.name + " -> 0 KB");
            }
            return 0;
        }

        // Base case: file (leaf node)
        if (!target.isDirectory) {
            if (trace) {
                System.out.println(indent + "-> Base Case File: " + target.name + " returns " + target.sizeKB + " KB");
            }
            return target.sizeKB;
        }

        // Recursive case: directory
        visited.add(target);
        if (trace) {
            System.out.println(indent + "-> Push Directory: " + target.name + "/");
        }

        int totalSize = 0;
        for (FSNode child : target.children) {
            totalSize += calculateSizeRecursive(child, visited, depth + 1, trace);
        }

        if (trace) {
            System.out.println(indent + "<- Pop Directory: " + target.name + "/ returns " + totalSize + " KB");
        }
        return totalSize;
    }

    /**
     * Question (d): Iterative size calculation using an explicit Stack.
     */
    public static int calculateSizeIterative(FSNode root) {
        if (root == null) return 0;

        int totalSize = 0;
        Deque<FSNode> stack = new ArrayDeque<>();
        Set<FSNode> visited = new HashSet<>();

        stack.push(root);
        while (!stack.isEmpty()) {
            FSNode current = stack.pop();
            FSNode target = (current.symlinkTarget != null) ? current.symlinkTarget : current;

            if (visited.contains(target)) {
                continue;
            }

            if (!target.isDirectory) {
                totalSize += target.sizeKB;
            } else {
                visited.add(target);
                for (FSNode child : target.children) {
                    stack.push(child);
                }
            }
        }
        return totalSize;
    }
}
