import java.util.HashSet;

/**
 * Problem 1: Understanding Recursion Mechanics
 * Demonstrates recursive directory size calculation, call stack tracing,
 * iterative comparison, and symbolic link cycle handling.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Problem 1: Understanding Recursion Mechanics ===\n");

        Utils.FSNode projectRoot = Utils.buildSampleProjectTree();

        System.out.println("1. Recursive Execution & Call Stack Trace:");
        int recursiveTotal = Utils.calculateSizeRecursive(projectRoot, new HashSet<>(), 0, true);
        System.out.println("Total Project Size (Recursive): " + recursiveTotal + " KB\n");

        System.out.println("2. Iterative Approach (Explicit Stack):");
        int iterativeTotal = Utils.calculateSizeIterative(projectRoot);
        System.out.println("Total Project Size (Iterative): " + iterativeTotal + " KB\n");

        System.out.println("3. Symbolic Link Cycle Handling Test:");
        Utils.FSNode guidesDir = projectRoot.children.get(1).children.get(1); // project/docs/guides
        Utils.FSNode cycleLink = Utils.FSNode.createSymlink("back_to_project", projectRoot);
        guidesDir.addChild(cycleLink);

        int safeTotal = Utils.calculateSizeRecursive(projectRoot, new HashSet<>(), 0, true);
        System.out.println("Total Size with Cycle Protection: " + safeTotal + " KB");
    }
}
