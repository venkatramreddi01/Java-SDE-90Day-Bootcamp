package dp;

/**
 * ============================================================
 *  DAY 53 — 0/1 Knapsack Pattern: Partition & Target Sum
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 416 — Partition Equal Subset Sum (Boolean 0/1 Knapsack)
 *   2. LeetCode 494 — Target Sum                 (Counting 0/1 Knapsack)
 *
 *  KEY RULE (0/1 vs Unbounded):
 *   Each number can be chosen AT MOST ONCE -> inner sum loop MUST run
 *   BACKWARD (from target down to num) so dp[s - num] always reflects
 *   the state BEFORE including the current number.
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(N * Target)
 *   - Space Complexity: O(Target) using 1D rolling DP array
 * ============================================================
 */
public class KnapsackDP {

    // --------------------------------------------------------
    //  1. LC 416: Partition Equal Subset Sum
    // --------------------------------------------------------
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) totalSum += num;

        // Odd total sum cannot be split into two equal integer subsets
        if (totalSum % 2 != 0) return false;

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; // Base case: sum 0 is always achievable (empty subset)

        for (int num : nums) {
            // BACKWARD loop prevents reusing the same element twice
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
            if (dp[target]) return true; // Early exit once target is reachable
        }
        return dp[target];
    }

    // --------------------------------------------------------
    //  2. LC 494: Target Sum
    //
    //  Math Reduction:
    //   sum(P) - sum(N) = target
    //   sum(P) + sum(N) = totalSum
    //   => sum(P) = (totalSum + target) / 2
    // --------------------------------------------------------
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int num : nums) totalSum += num;

        // Guard: impossible target magnitude or non-integer subset sum
        if (Math.abs(target) > totalSum || (totalSum + target) % 2 != 0) {
            return 0;
        }

        int subsetTarget = (totalSum + target) / 2;
        int[] dp = new int[subsetTarget + 1];
        dp[0] = 1; // 1 way to form sum 0 (before processing zeros)

        for (int num : nums) {
            // BACKWARD loop handles 0/1 selection AND naturally doubles counts when num == 0
            for (int s = subsetTarget; s >= num; s--) {
                dp[s] += dp[s - num];
            }
        }
        return dp[subsetTarget];
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        KnapsackDP solver = new KnapsackDP();

        // Test 1: LC 416
        System.out.println("=== LC 416: Partition Equal Subset Sum ===");
        System.out.println("[1, 5, 11, 5] (Expect true):  " + solver.canPartition(new int[]{1, 5, 11, 5}));
        System.out.println("[1, 2, 3, 5]  (Expect false): " + solver.canPartition(new int[]{1, 2, 3, 5}));

        // Test 2: LC 494
        System.out.println("\n=== LC 494: Target Sum ===");
        System.out.println("[1, 1, 1, 1, 1], target=3 (Expect 5): " + solver.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3));
        System.out.println("[1, 1, 1], target=2       (Expect 0): " + solver.findTargetSumWays(new int[]{1, 1, 1}, 2));
        System.out.println("[0, 0, 1], target=1       (Expect 4): " + solver.findTargetSumWays(new int[]{0, 0, 1}, 1));
    }
}
