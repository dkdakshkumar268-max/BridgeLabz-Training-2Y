import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Prblm-4: Sliding Window Maximum
 * Uses a monotonic decreasing Deque of indices to find the maximum in each window of size k in O(n).
 */
public class Main {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 0 || k <= 0) return new int[0];
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // Remove indices outside current window
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // Maintain decreasing order in deque
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-4: Sliding Window Maximum ===");
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] maxes = maxSlidingWindow(nums, k);
        System.out.println("Array: " + Arrays.toString(nums) + ", k = " + k);
        System.out.println("Window Maximums: " + Arrays.toString(maxes));
    }
}
