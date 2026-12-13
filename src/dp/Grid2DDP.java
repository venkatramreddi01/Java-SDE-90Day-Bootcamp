package dp;

import java.util.Arrays;

/**
 * ============================================================
 *  DAY 51 — 2D Grid Dynamic Programming
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 62 — Unique Paths
 *   2. LeetCode 64 — Minimum Path Sum
 *
 *  WHY DP WORKS HERE:
 *   Since moves are restricted to Down or Right only, the grid
 *   forms a DAG (no cycles possible), letting us compute states
 *   row-by-row from top-left (0,0) to bottom-right (m-1,n-1).
 *
 *  COMPLEXITY:
 *   - 2D Tabulation  : Time O(M * N), Space O(M * N)
 *   - 1D Rolling Row : Time O(M * N), Space O(N)
 * ============================================================
 */
public class Grid2DDP {

    // --------------------------------------------------------
    //  1A. LC 62: Unique Paths — 2D Tabulation
    // --------------------------------------------------------
    public int uniquePaths2D(int m, int n) {
        int[][] dp = new int[m][n];

        // Base cases: first row and first column each have exactly 1 path
        for (int r = 0; r < m; r++) dp[r][0] = 1;
        for (int c = 0; c < n; c++) dp[0][c] = 1;

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                // Paths from Above + Paths from Left
                dp[r][c] = dp[r - 1][c] + dp[r][c - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    // --------------------------------------------------------
    //  1B. LC 62: Unique Paths — Space-Optimized O(N) Rolling Row
    // --------------------------------------------------------
    public int uniquePathsOptimal(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // Represents Row 0

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                // Right-hand dp[c] = Above (prev row), dp[c-1] = Left (current row)
                dp[c] = dp[c] + dp[c - 1];
            }
        }
        return dp[n - 1];
    }

    // --------------------------------------------------------
    //  2A. LC 64: Minimum Path Sum — 2D Tabulation
    // --------------------------------------------------------
    public int minPathSum2D(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];

        // Fill Row 0 (only reachable from left)
        for (int c = 1; c < n; c++) {
            dp[0][c] = dp[0][c - 1] + grid[0][c];
        }

        // Fill Col 0 (only reachable from above)
        for (int r = 1; r < m; r++) {
            dp[r][0] = dp[r - 1][0] + grid[r][0];
        }

        // Fill inner cells
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                dp[r][c] = grid[r][c] + Math.min(dp[r - 1][c], dp[r][c - 1]);
            }
        }
        return dp[m - 1][n - 1];
    }

    // --------------------------------------------------------
    //  2B. LC 64: Minimum Path Sum — Space-Optimized O(N)
    // --------------------------------------------------------
    public int minPathSumOptimal(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];

        // Seed Row 0
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }

        // Process Rows 1..m-1
        for (int r = 1; r < m; r++) {
            dp[0] += grid[r][0]; // Col 0 can only come from above
            for (int c = 1; c < n; c++) {
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[n - 1];
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        Grid2DDP solver = new Grid2DDP();

        // Test 1: Unique Paths 3x7 -> Expect 28, 3x4 -> Expect 10
        System.out.println("=== LC 62: Unique Paths ===");
        System.out.println("3x4 2D      (Expect 10): " + solver.uniquePaths2D(3, 4));
        System.out.println("3x7 Optimal (Expect 28): " + solver.uniquePathsOptimal(3, 7));

        // Test 2: Minimum Path Sum
        int[][] grid1 = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println("\n=== LC 64: Minimum Path Sum ===");
        System.out.println("3x3 2D      (Expect 7): " + solver.minPathSum2D(grid1));
        System.out.println("3x3 Optimal (Expect 7): " + solver.minPathSumOptimal(grid1));

        int[][] grid2 = {
            {1, 3, 1},
            {1, 5, 1}
        };
        System.out.println("2x3 Optimal (Expect 6): " + solver.minPathSumOptimal(grid2));
    }
}
