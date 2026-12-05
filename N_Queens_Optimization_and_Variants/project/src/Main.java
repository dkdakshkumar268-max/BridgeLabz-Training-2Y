import java.util.Arrays;

/**
 * Problem 3: N-Queens Optimization and Variants
 * Demonstrates 8-Queens search space metrics, 4-Queens step-by-step trace,
 * fast single-solution mode, and N-Queens with Forbidden Squares.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Problem 3: N-Queens Optimization and Variants ===\n");

        // Question (a): 8-Queens Search Space Comparison
        System.out.println("1. 8-Queens Search Space Analysis:");
        long onePerRow = (long) Math.pow(8, 8);
        long permutations = 40320L; // 8!
        Utils.SolveStats stats8All = Utils.solveNQueens(8, false, false, null);
        Utils.SolveStats stats8One = Utils.solveNQueens(8, true, false, null);
        System.out.println("  One queen per row (8^8): " + onePerRow);
        System.out.println("  One queen per row & col (8!): " + permutations);
        System.out.println("  Backtracking positions checked (all 92 solutions): " + stats8All.positionsExplored);
        System.out.println("  Backtracking positions checked (first solution only): " + stats8One.positionsExplored);
        System.out.println();

        // Question (c) & (d): Trace for N = 4 (First Valid Solution)
        System.out.println("2. Step-by-Step Trace for N = 4 (Find First Valid Solution):");
        Utils.SolveStats stats4 = Utils.solveNQueens(4, true, true, null);
        System.out.println("\nFirst Valid 4-Queens Board:");
        Utils.printBoard(stats4.solutions.get(0));
        System.out.println();

        // Question (e): N-Queens with Forbidden Squares (N = 4)
        System.out.println("3. N-Queens with Forbidden Squares (N = 4, forbidding (0,1) and (2,0)):");
        boolean[][] forbidden = new boolean[4][4];
        forbidden[0][1] = true; // blocks the first standard solution [1, 3, 0, 2]
        forbidden[2][0] = true;
        Utils.SolveStats statsForbidden = Utils.solveNQueens(4, false, false, forbidden);
        System.out.println("  Valid solutions with forbidden squares: " + statsForbidden.solutions.size());
        for (int[] sol : statsForbidden.solutions) {
            System.out.println("  Solution board = " + Arrays.toString(sol));
            Utils.printBoard(sol);
            System.out.println();
        }
    }
}
