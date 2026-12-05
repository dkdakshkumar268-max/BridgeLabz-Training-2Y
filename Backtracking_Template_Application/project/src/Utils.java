import java.util.ArrayList;
import java.util.List;

/**
 * Problem 2: Backtracking Template Application
 * Word Puzzle Game: Searches for a target word in a 2D character grid
 * allowing horizontal, vertical, and diagonal movement (8 directions),
 * using each cell at most once per word.
 */
public class Utils {

    // 8 directions: Up, Down, Left, Right, and 4 Diagonals
    private static final int[] D_ROW = {-1, -1, -1,  0, 0,  1, 1, 1};
    private static final int[] D_COL = {-1,  0,  1, -1, 1, -1, 0, 1};

    public static class Cell {
        public final int row;
        public final int col;
        public final char ch;

        public Cell(int row, int col, char ch) {
            this.row = row;
            this.col = col;
            this.ch = ch;
        }

        @Override
        public String toString() {
            return ch + "(" + row + "," + col + ")";
        }
    }

    /**
     * Checks if the target word exists in the grid (stops at first valid path)
     * and optionally prints a step-by-step backtracking trace.
     */
    public static boolean wordExists(char[][] grid, String word, boolean trace) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        List<Cell> currentPath = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == word.charAt(0)) {
                    if (backtrackSingle(grid, word, 0, r, c, visited, currentPath, trace)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean backtrackSingle(
            char[][] grid, String word, int idx, int r, int c,
            boolean[][] visited, List<Cell> path, boolean trace) {

        String indent = "  ".repeat(idx);

        // Constraints check
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return false;
        }
        if (visited[r][c] || grid[r][c] != word.charAt(idx)) {
            return false;
        }

        // Make choice
        visited[r][c] = true;
        Cell cell = new Cell(r, c, grid[r][c]);
        path.add(cell);
        if (trace) {
            System.out.println(indent + "Choose " + cell + " [index=" + idx + "]");
        }

        // Goal condition: matched all characters
        if (idx == word.length() - 1) {
            if (trace) {
                System.out.println(indent + "GOAL REACHED! Path: " + path);
            }
            return true;
        }

        // Explore all 8 adjacent choices
        for (int d = 0; d < 8; d++) {
            int nr = r + D_ROW[d];
            int nc = c + D_COL[d];
            if (backtrackSingle(grid, word, idx + 1, nr, nc, visited, path, trace)) {
                return true;
            }
        }

        // Undo choice (Backtrack)
        visited[r][c] = false;
        path.remove(path.size() - 1);
        if (trace) {
            System.out.println(indent + "Backtrack from " + cell + " (restored state)");
        }
        return false;
    }

    /**
     * Question (e): Finds ALL possible ways/paths to form the target word.
     */
    public static List<List<Cell>> findAllPaths(char[][] grid, String word) {
        List<List<Cell>> allPaths = new ArrayList<>();
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        List<Cell> currentPath = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == word.charAt(0)) {
                    backtrackAll(grid, word, 0, r, c, visited, currentPath, allPaths);
                }
            }
        }
        return allPaths;
    }

    private static void backtrackAll(
            char[][] grid, String word, int idx, int r, int c,
            boolean[][] visited, List<Cell> path, List<List<Cell>> allPaths) {

        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return;
        }
        if (visited[r][c] || grid[r][c] != word.charAt(idx)) {
            return;
        }

        // Make choice
        visited[r][c] = true;
        path.add(new Cell(r, c, grid[r][c]));

        if (idx == word.length() - 1) {
            allPaths.add(new ArrayList<>(path));
        } else {
            for (int d = 0; d < 8; d++) {
                backtrackAll(grid, word, idx + 1, r + D_ROW[d], c + D_COL[d], visited, path, allPaths);
            }
        }

        // Undo choice (Backtrack)
        visited[r][c] = false;
        path.remove(path.size() - 1);
    }
}
