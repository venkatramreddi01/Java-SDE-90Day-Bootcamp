package dp;

/**
 * ============================================================
 *  DAY 52 — 2D String Dynamic Programming: LCS & Edit Distance
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 1143 — Longest Common Subsequence (LCS)
 *   2. LeetCode 72   — Edit Distance (Levenshtein Distance)
 *
 *  CORE TRICK:
 *   Allocate int[m + 1][n + 1] so Row 0 and Col 0 represent
 *   empty string "", eliminating negative-index boundary checks.
 *   Index (i, j) compares s1.charAt(i - 1) vs s2.charAt(j - 1).
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(M * N)
 *   - Space Complexity: O(M * N) for 2D table (or O(min(M, N)) rolling row)
 * ============================================================
 */
public class String2DDP {

    // --------------------------------------------------------
    //  1A. LC 1143: Longest Common Subsequence — 2D Tabulation
    // --------------------------------------------------------
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    // Match: extend diagonal subproblem by +1
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    // Mismatch: best of skipping char from text1 (Above) or text2 (Left)
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    // --------------------------------------------------------
    //  1B. LC 1143: LCS Space-Optimized — O(N) Rolling Row
    // --------------------------------------------------------
    public int longestCommonSubsequenceOptimal(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            int prevDiag = 0; // Holds dp[i - 1][j - 1]
            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // Save old dp[i - 1][j] before overwriting
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = 1 + prevDiag;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prevDiag = temp;
            }
        }
        return dp[n];
    }

    // --------------------------------------------------------
    //  2. LC 72: Edit Distance (Insert, Delete, Replace)
    // --------------------------------------------------------
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Base cases: transforming to/from empty string
        for (int i = 0; i <= m; i++) dp[i][0] = i; // i deletions
        for (int j = 0; j <= n; j++) dp[0][j] = j; // j insertions

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // Characters match: 0 edit cost!
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int insert  = dp[i][j - 1];     // Left
                    int delete  = dp[i - 1][j];     // Above
                    int replace = dp[i - 1][j - 1]; // Diagonal
                    dp[i][j] = 1 + Math.min(replace, Math.min(insert, delete));
                }
            }
        }
        return dp[m][n];
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        String2DDP solver = new String2DDP();

        // Test 1: LCS ("abcde", "ace" -> Expect 3)
        System.out.println("=== LC 1143: Longest Common Subsequence ===");
        System.out.println("LCS('abcde', 'ace') 2D  (Expect 3): " + solver.longestCommonSubsequence("abcde", "ace"));
        System.out.println("LCS('abcde', 'ace') Opt (Expect 3): " + solver.longestCommonSubsequenceOptimal("abcde", "ace"));
        System.out.println("LCS('ab', 'acb')        (Expect 2): " + solver.longestCommonSubsequence("ab", "acb"));

        // Test 2: Edit Distance
        System.out.println("\n=== LC 72: Edit Distance ===");
        System.out.println("'cat' -> 'cut'          (Expect 1): " + solver.minDistance("cat", "cut"));
        System.out.println("'horse' -> 'ros'        (Expect 3): " + solver.minDistance("horse", "ros"));
        System.out.println("'intention' -> 'execution' (Expect 5): " + solver.minDistance("intention", "execution"));
    }
}
