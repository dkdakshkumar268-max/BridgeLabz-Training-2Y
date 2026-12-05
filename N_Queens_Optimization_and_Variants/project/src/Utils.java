import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem 3: N-Queens Optimization and Variants
 * Implements:
 * - 1D board representation (board[row] = col)
 * - O(1) column & diagonal tracking arrays (cols, leftDiag, rightDiag)
 * - Step-by-step trace for N = 4
 * - Fast single-solution mode (early exit)
 * - Forbidden squares variant
 * - Exact node/position exploration counter for N = 8
 */
public class Utils {

    public static class SolveStats {
        public int positionsExplored = 0;
        public final List<int[]> solutions = new ArrayList<>();
    }

    /**
     * Question (b), (c), (d): Optimized N-Queens solver.
     *
     * @param n         Board size (N x N)
     * @param findOne   If true, stops as soon as the first valid solution is found
     * @param trace     If true, prints board[] and diagonal array states at each step
     * @param forbidden Optional N x N matrix where true means queen cannot be placed
     * @return SolveStats containing solutions and number of positions explored
     */
    public static SolveStats solveNQueens(int n, boolean findOne, boolean trace, boolean[][] forbidden) {
        int[] board = new int[n];
        Arrays.fill(board, -1);

        boolean[] cols = new boolean[n];
        boolean[] leftDiag = new boolean[2 * n - 1];  // index: row - col + (n - 1)
        boolean[] rightDiag = new boolean[2 * n - 1]; // index: row + col

        SolveStats stats = new SolveStats();
        backtrack(0, n, board, cols, leftDiag, rightDiag, forbidden, findOne, trace, stats);
        return stats;
    }

    private static boolean backtrack(
            int row, int n, int[] board,
            boolean[] cols, boolean[] leftDiag, boolean[] rightDiag,
            boolean[][] forbidden, boolean findOne, boolean trace, SolveStats stats) {

        if (row == n) {
            stats.solutions.add(board.clone());
            if (trace) {
                System.out.println("  [SOLUTION FOUND] board = " + Arrays.toString(board));
            }
            return true;
        }

        for (int col = 0; col < n; col++) {
            stats.positionsExplored++;

            if (forbidden != null && forbidden[row][col]) {
                continue;
            }

            int ld = row - col + (n - 1);
            int rd = row + col;

            // O(1) conflict check
            if (cols[col] || leftDiag[ld] || rightDiag[rd]) {
                continue;
            }

            // Make choice
            board[row] = col;
            cols[col] = true;
            leftDiag[ld] = true;
            rightDiag[rd] = true;

            if (trace) {
                System.out.println("  Place Q(" + row + "," + col + ") -> board=" + Arrays.toString(board)
                        + " | cols=" + formatBool(cols)
                        + " | leftDiag=" + formatBool(leftDiag)
                        + " | rightDiag=" + formatBool(rightDiag));
            }

            // Recurse
            boolean found = backtrack(row + 1, n, board, cols, leftDiag, rightDiag, forbidden, findOne, trace, stats);
            if (found && findOne) {
                return true;
            }

            // Undo choice (Backtrack)
            board[row] = -1;
            cols[col] = false;
            leftDiag[ld] = false;
            rightDiag[rd] = false;

            if (trace) {
                System.out.println("  Backtrack Q(" + row + "," + col + ") -> board=" + Arrays.toString(board));
            }
        }
        return false;
    }

    private static String formatBool(boolean[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i] ? '1' : '0');
        }
        sb.append("]");
        return sb.toString();
    }

    public static void printBoard(int[] board) {
        int n = board.length;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(board[r] == c ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}
