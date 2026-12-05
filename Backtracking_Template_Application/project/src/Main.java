import java.util.List;

/**
 * Problem 2: Backtracking Template Application
 * Solves the 4x4 Word Puzzle Grid for the target word "DREAM".
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Problem 2: Backtracking Template Application ===\n");

        char[][] grid = {
            {'C', 'A', 'T', 'S'},
            {'O', 'R', 'E', 'A'},
            {'D', 'E', 'A', 'M'},
            {'E', 'L', 'L', 'S'}
        };
        String targetWord = "DREAM";

        System.out.println("Grid:");
        for (char[] row : grid) {
            for (char ch : row) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        System.out.println("\nTarget Word: \"" + targetWord + "\"\n");

        System.out.println("1. Execution Trace (First Valid Path):");
        boolean found = Utils.wordExists(grid, targetWord, true);
        System.out.println("Can \"" + targetWord + "\" be formed? " + found + "\n");

        System.out.println("2. All Possible Ways to Form \"" + targetWord + "\":");
        List<List<Utils.Cell>> allPaths = Utils.findAllPaths(grid, targetWord);
        System.out.println("Total paths found: " + allPaths.size());
        for (int i = 0; i < allPaths.size(); i++) {
            System.out.println("  Path " + (i + 1) + ": " + allPaths.get(i));
        }
    }
}
