import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Prblm-3: Stock Span Problem
 * Calculates the span for each day (number of consecutive days before/including today
 * where price <= today's price) using a monotonic decreasing stack of indices.
 */
public class Main {

    public static int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
                stack.pop();
            }
            span[i] = stack.isEmpty() ? (i + 1) : (i - stack.peek());
            stack.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-3: Stock Span Problem ===");
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] spans = calculateSpan(prices);
        System.out.println("Prices: " + Arrays.toString(prices));
        System.out.println("Spans:  " + Arrays.toString(spans));
    }
}
