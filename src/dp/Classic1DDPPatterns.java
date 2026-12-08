package dp;

import java.util.Arrays;

/**
 * ============================================================
 *  DAY 49 — Classic 1D DP Patterns: Coin Change & LIS
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 322 — Coin Change (Unbounded Selection 1D DP)
 *   2. LeetCode 300 — Longest Increasing Subsequence (Ending-at-i DP + Binary Search)
 *
 *  COMPLEXITY:
 *   - LC 322: Time O(amount * coins.length), Space O(amount)
 *   - LC 300 (Standard DP): Time O(N^2), Space O(N)
 *   - LC 300 (Binary Search): Time O(N log N), Space O(N)
 * ============================================================
 */
public class Classic1DDPPatterns {

    // --------------------------------------------------------
    //  1. LC 322: Coin Change (Minimum Coins for Target Amount)
    //
    //  dp[x] = minimum number of coins required to sum to x
    //  Safe Infinity Sentinel: amount + 1 (avoids Integer.MAX_VALUE overflow)
    // --------------------------------------------------------
    public int coinChange(int[] coins, int amount) {
        int maxSentinel = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, maxSentinel);
        dp[0] = 0; // Base case: 0 coins needed to form amount 0

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x) {
                    dp[x] = Math.min(dp[x], 1 + dp[x - coin]);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

    // --------------------------------------------------------
    //  2A. LC 300: Longest Increasing Subsequence — O(N^2) DP
    //
    //  dp[i] = length of LIS strictly ending at index i
    // --------------------------------------------------------
    public int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // Every element alone is an LIS of length 1

        int maxLIS = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLIS = Math.max(maxLIS, dp[i]);
        }

        return maxLIS;
    }

    // --------------------------------------------------------
    //  2B. LC 300: LIS Optimal — O(N log N) Tails + Binary Search
    //
    //  tails[len] = smallest possible tail value of an increasing
    //               subsequence of length (len + 1).
    //  Use Binary Search (lower_bound) to find first index >= num.
    // --------------------------------------------------------
    public int lengthOfLISOptimal(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < num) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = num;
            if (lo == size) {
                size++; // Extended longest subsequence found so far!
            }
        }
        return size;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        Classic1DDPPatterns solver = new Classic1DDPPatterns();

        // Test 1: Coin Change where Greedy fails ([1, 3, 4], amount = 6 -> Expect 2)
        int[] coins1 = {1, 3, 4};
        System.out.println("=== LC 322: Coin Change ===");
        System.out.println("Greedy-trap [1,3,4], target 6 (Expect 2): " + solver.coinChange(coins1, 6));

        // Test 2: Coin Change impossible ([2], amount = 3 -> Expect -1)
        System.out.println("Impossible [2], target 3 (Expect -1): " + solver.coinChange(new int[]{2}, 3));

        // Test 3: LIS ([10, 9, 2, 5, 3, 7, 101, 18] -> Expect 4)
        int[] nums1 = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("\n=== LC 300: Longest Increasing Subsequence ===");
        System.out.println("O(N^2) DP      (Expect 4): " + solver.lengthOfLIS(nums1));
        System.out.println("O(N log N) Opt (Expect 4): " + solver.lengthOfLISOptimal(nums1));

        // Test 4: LIS ending before last index ([2, 5, 3, 1] -> Expect 2)
        int[] nums2 = {2, 5, 3, 1};
        System.out.println("Early peak [2,5,3,1] (Expect 2): " + solver.lengthOfLIS(nums2));
    }
}
