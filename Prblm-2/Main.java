import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Prblm-2: Sort a Stack Using Recursion
 * Sorts elements in ascending order (smallest at bottom, largest at top) using recursion.
 */
public class Main {

    public static void sortStack(Deque<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int top = stack.pop();
        sortStack(stack);
        insertSorted(stack, top);
    }

    private static void insertSorted(Deque<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-2: Sort a Stack Using Recursion ===");
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(30);
        stack.push(-5);
        stack.push(18);
        stack.push(14);
        stack.push(-3);

        System.out.println("Original Stack (top -> bottom): " + stack);
        sortStack(stack);
        System.out.println("Sorted Stack (top -> bottom, descending from top): " + stack);
    }
}
