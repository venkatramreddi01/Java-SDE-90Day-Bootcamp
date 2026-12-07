package dp;

import java.util.Arrays;

/**
 * ============================================================
 *  DAY 48 — Dynamic Programming (1D DP Foundations)
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 70  — Climbing Stairs
 *   2. LeetCode 198 — House Robber (Pick vs Skip Pattern)
 *
 *  THE 3 EVOLUTION STAGES OF DP:
 *   1. Top-Down Memoization : Recursion + Cache (O(N) time, O(N) stack + heap)
 *   2. Bottom-Up Tabulation : Iterative dp[]   (O(N) time, O(N) array, no stack risk)
 *   3. Space-Optimized DP   : Two rolling vars (O(N) time, O(1) space!)
 * ============================================================
 */
public class DP1DFoundations {

    // --------------------------------------------------------
    //  PROBLEM 1: LC 70 — Climbing Stairs
    //  Recurrence: dp[i] = dp[i - 1] + dp[i - 2]
    // --------------------------------------------------------

    // Stage 1: Top-Down Memoization
    public int climbStairsMemo(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return climbHelper(n, memo);
    }

    private int climbHelper(int n, int[] memo) {
        if (n <= 2) return n;
        if (memo[n] != -1) return memo[n]; // Cache hit!
        return memo[n] = climbHelper(n - 1, memo) + climbHelper(n - 2, memo);
    }

    // Stage 2: Bottom-Up Tabulation
    public int climbStairsTabulation(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // Stage 3: Space-Optimized O(1) Space
    public int climbStairsOptimal(int n) {
        if (n <= 2) return n;
        int prev2 = 1; // ways(1)
        int prev1 = 2; // ways(2)
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // --------------------------------------------------------
    //  PROBLEM 2: LC 198 — House Robber (Pick vs Skip Pattern)
    //  Recurrence: dp[i] = max(dp[i - 1], nums[i] + dp[i - 2])
    // --------------------------------------------------------

    // Stage 1: Top-Down Memoization (initialize memo to -1 since 0 loot is valid)
    public int robMemo(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return robHelper(nums, nums.length - 1, memo);
    }

    private int robHelper(int[] nums, int i, int[] memo) {
        if (i < 0) return 0;
        if (memo[i] != -1) return memo[i];

        int robCurrent  = nums[i] + robHelper(nums, i - 2, memo); // Pick
        int skipCurrent = robHelper(nums, i - 1, memo);           // Skip
        return memo[i] = Math.max(robCurrent, skipCurrent);
    }

    // Stage 2: Bottom-Up Tabulation
    public int robTabulation(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }
        return dp[nums.length - 1];
    }

    // Stage 3: Space-Optimized O(1) Space
    public int robOptimal(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int prev2 = 0; // Best up to i - 2
        int prev1 = 0; // Best up to i - 1

        for (int money : nums) {
            int curr = Math.max(prev1, money + prev2);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        DP1DFoundations solver = new DP1DFoundations();

        // Test 1: Climbing Stairs (n = 5 -> Expect 8)
        System.out.println("=== LC 70: Climbing Stairs (n = 5) ===");
        System.out.println("Memoization (Expect 8): " + solver.climbStairsMemo(5));
        System.out.println("Tabulation  (Expect 8): " + solver.climbStairsTabulation(5));
        System.out.println("Optimal O(1)(Expect 8): " + solver.climbStairsOptimal(5));

        // Test 2: House Robber ([2, 7, 9, 3, 1] -> Expect 12)
        int[] houses1 = {2, 7, 9, 3, 1};
        System.out.println("\n=== LC 198: House Robber [2, 7, 9, 3, 1] ===");
        System.out.println("Memoization (Expect 12): " + solver.robMemo(houses1));
        System.out.println("Tabulation  (Expect 12): " + solver.robTabulation(houses1));
        System.out.println("Optimal O(1)(Expect 12): " + solver.robOptimal(houses1));

        // Test 3: Edge case with 0 values ([0, 0, 0] -> Expect 0)
        int[] housesZero = {0, 0, 0};
        System.out.println("Zero houses (Expect 0):  " + solver.robMemo(housesZero));
    }
}
