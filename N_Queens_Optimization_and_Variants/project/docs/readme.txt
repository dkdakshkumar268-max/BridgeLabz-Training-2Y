Problem 3: N-Queens Optimization and Variants
=============================================

Answers:

(a) 8-Queens Search Space Calculations:
    - Brute Force (without optimization):
      C(64, 8) = 4,426,165,368 combinations (or 64^8 if ordered).
    - With "One Queen Per Row" constraint:
      8^8 = 16,777,216 placements (or 8! = 40,320 with one per column).
    - Backtracking Actual Exploration:
      Backtracking prunes invalid branches immediately upon column/diagonal
      conflicts, checking only ~15,720 candidate positions for all 92 solutions
      (and ~876 positions to find the first valid solution).

(b) Optimized Solution (1D Array + Diagonal Tracking):
    - 1D array `board[row] = col` reduces board space from O(N^2) to O(N).
    - Boolean arrays `cols[col]`, `leftDiag[row - col + N - 1]`, and
      `rightDiag[row + col]` reduce `isSafe()` from O(N) to O(1) time.

(c) Trace for N = 4:
    - Row 0: Try (0,0) -> board=[0,-1,-1,-1] -> Row 1: (1,2) -> Row 2: dead end -> Backtrack.
    - Row 1: Try (1,3) -> Row 2: (2,1) -> Row 3: dead end -> Backtrack to Row 0.
    - Row 0: Try (0,1) -> Row 1: (1,3) -> Row 2: (2,0) -> Row 3: (3,2) -> SOLUTION [1, 3, 0, 2].

(d) Finding Just ONE Valid Solution Quickly:
    - Return `boolean` from `backtrack()`. As soon as `row == N`, return `true`
      and immediately unwind all recursive calls instead of continuing to search.

(e) N-Queens with Forbidden Squares:
    - Add a `boolean[][] forbidden` check (`if (forbidden[row][col]) continue;`)
      before placing a queen.
    - Complexity impact: Worst-case asymptotic complexity remains O(N!), but
      practically the search space shrinks because forbidden squares prune
      branches early without extra recursive calls.
