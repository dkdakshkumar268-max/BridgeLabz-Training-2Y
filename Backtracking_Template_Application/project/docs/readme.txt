Problem 2: Backtracking Template Application
==============================================

Grid (4x4):
C A T S
O R E A
D E A M
E L L S

Target Word: "DREAM"

Answers:

(a) Backtracking Algorithm Design:
    - State Representation: Current cell coordinates (row, col), current index
      `idx` in the target word, a `visited[N][M]` boolean matrix, and `path` list.
    - Choices at Each Step: Up to 8 adjacent cells (horizontal, vertical, diagonal).
    - Constraints:
        1. Cell (nr, nc) must be within grid bounds (0 <= nr < N, 0 <= nc < M).
        2. Cell must not be visited in the current path (!visited[nr][nc]).
        3. grid[nr][nc] must match word[idx].
    - Goal Condition: `idx == word.length() - 1` (all characters matched).

(b) Decision Tree for "DREAM":
    Start at D(2,0)
    └── R(1,1)
        ├── E(1,2)
        │   ├── A(0,1) -> no 'M' neighbor [BACKTRACK]
        │   ├── A(1,3) -> M(2,3) [SUCCESS: Path 2]
        │   └── A(2,2) -> M(2,3) [SUCCESS: Path 1]
        └── E(2,1)
            └── A(2,2) -> M(2,3) [SUCCESS: Path 3]

(c) Execution Trace & State Restoration:
    When a cell matches, we mark `visited[r][c] = true` and append to `path`.
    If none of the 8 neighbors complete the word (e.g., A(0,1) has no adjacent 'M'),
    we undo the choice by setting `visited[r][c] = false` and removing the last
    cell from `path` before trying the next neighbor.

(d) Worst-Case Time Complexity:
    O(N * M * 8^L), where N x M is the grid size and L is the word length.
    At each of the N*M starting cells, we branch up to 8 directions (7 after the
    first step, so tightly O(N * M * 8 * 7^(L-2))) up to depth L.

(e) Finding ALL Possible Ways:
    - Instead of returning `true` immediately when `idx == word.length() - 1`,
      record a copy of `path` in `allPaths` (`List<List<Cell>>`) and continue
      backtracking (`visited[r][c] = false`, pop from `path`) to explore all
      remaining branches.
