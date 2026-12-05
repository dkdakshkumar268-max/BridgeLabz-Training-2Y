import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Prblm-6 (Hash Map 1): Find All Subarrays with Zero Sum
 * Uses a HashMap storing prefix sum -> list of indices where that sum occurred.
 */
public class Main {

    public static List<int[]> findZeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> prefixMap = new HashMap<>();
        prefixMap.computeIfAbsent(0, k -> new ArrayList<>()).add(-1);

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (prefixMap.containsKey(sum)) {
                for (int startIdx : prefixMap.get(sum)) {
                    result.add(new int[]{startIdx + 1, i});
                }
            }
            prefixMap.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Prblm-6: Find All Subarrays with Zero Sum ===");
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        List<int[]> subarrays = findZeroSumSubarrays(arr);
        for (int[] range : subarrays) {
            System.out.println("  Zero-sum subarray found from index " + range[0] + " to " + range[1]);
        }
    }
}
