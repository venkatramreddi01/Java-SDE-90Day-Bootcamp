# Day 45 — Grid Graphs: DFS Flood Fill & Multi-Source BFS

## 📌 1. Treating a 2D Matrix as a Graph
- You do **not** need to build a `List<List<Integer>>` adjacency list for grids.
- Every cell `(r, c)` has up to 4 implicit edges defined by:
  ```java
  private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
  ```
- Time & Space Complexity on an $R \times C$ grid: **$O(R \cdot C)$** time and **$O(R \cdot C)$** worst-case space.

---

## 🏝️ 2. Number of Islands (LC 200) — Connected Components
- Scan every cell `(r, c)`. Whenever `grid[r][c] == '1'`:
  1. Increment `islands++`.
  2. Run DFS (or BFS) to flood-fill all connected `'1'`s to `'0'`.
- **Base Cases for `dfs(grid, r, c)`**:
  - Out of bounds (`r < 0 || r >= rows || c < 0 || c >= cols`)
  - Water or already visited (`grid[r][c] != '1'`)
- *Interview Note*: Modifying the input grid saves `boolean[][] visited` space. If the caller specifies the input is read-only, use a separate `boolean[][] visited` matrix.

---

## 🍊 3. Rotting Oranges (LC 994) — Multi-Source BFS
Why **Multi-Source BFS**?
- Multiple starting points spread rot **simultaneously**.
- Running single-source BFS or DFS one-by-one would fail to capture simultaneous parallel waves.

### Critical Edge Cases to Remember:
1. **`freshCount == 0` initially** $\rightarrow$ Return `0` immediately (0 minutes needed).
2. **Preventing off-by-one `minutes++`** $\rightarrow$ Only increment `minutes++` when `rottedAny == true` during a level wave (otherwise the final empty leaf wave adds an extra minute).
3. **Unreachable fresh oranges** $\rightarrow$ After BFS ends, check `freshCount == 0 ? minutes : -1`.
4. **Mark rotten immediately on enqueue** (`grid[nr][nc] = 2`) to prevent duplicate entries in the queue!

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
