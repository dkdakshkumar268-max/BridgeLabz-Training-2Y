import java.util.HashSet;
import java.util.Set;

/**
 * Prblm-7 (Hash Map 2): Check for a Pair with Given Sum in an Array
 * Uses a HashSet to check if (target - current) has already been seen in O(n) time.
 */
public class Main {

    public static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.println("  Found pair: (" + complement + ", " + num + ")");
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-7: Check for a Pair with Given Sum in an Array ===");
        int[] arr = {10, 15, 3, 7};
        int target = 17;
        System.out.println("Pair exists for target " + target + ": " + hasPairWithSum(arr, target));
    }
}
