package graphs;

import java.util.*;

/**
 * ============================================================
 *  DAY 45 — Grid Graphs (2D Matrix DFS & Multi-Source BFS)
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 200 — Number of Islands     (DFS Flood Fill)
 *   2. LeetCode 994 — Rotting Oranges       (Multi-Source BFS)
 *
 *  CORE PATTERN:
 *   A 2D matrix of size R x C is an implicit graph where each cell
 *   (r, c) connects to 4 neighbors via DIRS = {{-1,0},{1,0},{0,-1},{0,1}}.
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(R * C) — each cell visited at most once.
 *   - Space Complexity: O(R * C) — recursion call stack / BFS queue.
 * ============================================================
 */
public class GridGraphs {

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    // --------------------------------------------------------
    //  1. LC 200: Number of Islands (DFS Flood Fill)
    //
    //  Scan the grid. On each unvisited land cell ('1'):
    //   - Increment islands++
    //   - Flood-fill / sink all connected '1's to '0' via DFS
    // --------------------------------------------------------
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    sinkIslandDFS(grid, r, c);
                }
            }
        }
        return islands;
    }

    private void sinkIslandDFS(char[][] grid, int r, int c) {
        // Base case: out of bounds OR water / already sunk ('0')
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') {
            return;
        }

        // Mark visited by sinking land to water
        grid[r][c] = '0';

        // Explore all 4 directions
        for (int[] d : DIRS) {
            sinkIslandDFS(grid, r + d[0], c + d[1]);
        }
    }

    // --------------------------------------------------------
    //  2. LC 994: Rotting Oranges (Multi-Source BFS)
    //
    //  Step 1: Enqueue ALL initially rotten oranges (2) at t = 0,
    //          and count total fresh oranges (1).
    //  Step 2: Run level-order BFS; each wave = 1 minute.
    //  Step 3: Increment minutes ONLY if at least 1 fresh orange
    //          rotted during that wave.
    // --------------------------------------------------------
    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;

        // Seed Phase: collect all initial sources & count fresh oranges
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        // Edge case: no fresh oranges to begin with
        if (freshCount == 0) return 0;

        int minutes = 0;

        // Wave Phase: multi-source level-order BFS
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            boolean rottedAny = false;

            for (int i = 0; i < levelSize; i++) {
                int[] curr = queue.poll();
                int r = curr[0], c = curr[1];

                for (int[] d : DIRS) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;      // Rot immediately on enqueue!
                        freshCount--;
                        queue.offer(new int[]{nr, nc});
                        rottedAny = true;
                    }
                }
            }

            if (rottedAny) {
                minutes++;
            }
        }

        return freshCount == 0 ? minutes : -1;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        GridGraphs solver = new GridGraphs();

        // Test 1: Number of Islands (Expect 3)
        char[][] islandGrid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println("=== LC 200: Number of Islands ===");
        System.out.println("Islands count (Expect 3): " + solver.numIslands(islandGrid));

        // Test 2: Rotting Oranges — Reachable (Expect 4)
        int[][] orangeGrid1 = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
        System.out.println("\n=== LC 994: Rotting Oranges ===");
        System.out.println("Minutes (Expect 4): " + solver.orangesRotting(orangeGrid1));

        // Test 3: Rotting Oranges — Isolated Fresh Orange (Expect -1)
        int[][] orangeGrid2 = {
            {2, 1, 1},
            {0, 1, 1},
            {1, 0, 1}
        };
        System.out.println("Minutes unreachable (Expect -1): " + solver.orangesRotting(orangeGrid2));

        // Test 4: Rotting Oranges — Zero Fresh Oranges (Expect 0)
        int[][] orangeGrid3 = {{0, 2}};
        System.out.println("Minutes zero fresh (Expect 0): " + solver.orangesRotting(orangeGrid3));
    }
}
