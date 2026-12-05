import java.util.HashSet;
import java.util.Set;

/**
 * Prblm-8 (Hash Map 3): Longest Consecutive Sequence
 * Uses a HashSet for O(1) lookups and only starts counting from sequence beginnings in O(n).
 */
public class Main {

    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }

        int longest = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {
                int current = n;
                int streak = 1;
                while (set.contains(current + 1)) {
                    current++;
                    streak++;
                }
                longest = Math.max(longest, streak);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-8: Longest Consecutive Sequence ===");
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length: " + longestConsecutive(nums));
    }
}
