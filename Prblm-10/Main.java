import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Prblm-10 (Hash Map 5): Two Sum Problem
 * Finds two indices whose values add up to target in O(n) time using a HashMap.
 */
public class Main {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (indexMap.containsKey(complement)) {
                return new int[]{indexMap.get(complement), i};
            }
            indexMap.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-10: Two Sum Problem ===");
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] indices = twoSum(nums, target);
        System.out.println("Array: " + Arrays.toString(nums) + ", Target: " + target);
        System.out.println("Indices: " + Arrays.toString(indices));
    }
}
