# Day 49 — Classic 1D DP Patterns: Coin Change & LIS

## 🪙 1. Coin Change (LC 322 — Unbounded Target DP)

### Why Greedy Fails
With `coins = [1, 3, 4]` and `amount = 6`:
- Greedy takes `4 + 1 + 1` = **3 coins**.
- DP evaluates all denominations and finds `3 + 3` = **2 coins**.

### 4-Step Setup
- **State**: `dp[x]` = minimum coins to reach amount `x`.
- **Base Case**: `dp[0] = 0`; fill `dp[1..amount]` with **`amount + 1`** (avoids `1 + Integer.MAX_VALUE` integer overflow!).
- **Recurrence**:
  $$\text{dp}[x] = \min(\text{dp}[x], \; 1 + \text{dp}[x - \text{coin}]) \quad \forall \text{coin} \le x$$
- **Complexity**: $O(\text{amount} \times K)$ time, $O(\text{amount})$ space.

---

## 📈 2. Longest Increasing Subsequence (LC 300 — "Best Ending at `i`")

### Approach A: Standard 1D DP — $O(N^2)$ Time, $O(N)$ Space
- **State**: `dp[i]` = length of the LIS **ending at index `i`**.
- **Base Case**: Fill `dp` with `1`.
- **Recurrence**: For `0 <= j < i`, if `nums[j] < nums[i]`:
  $$\text{dp}[i] = \max(\text{dp}[i], \; \text{dp}[j] + 1)$$
- **Answer Trap**: Always track `max(dp[0..n-1])` — the LIS does **not** have to end at `n - 1`!

### Approach B: Patience Sorting + Binary Search — $O(N \log N)$ Time
- Maintain `tails[]` where `tails[k]` stores the **smallest possible ending value** of an increasing subsequence of length `k + 1`.
- For each `num`, binary search (`lower_bound`: first index where `tails[idx] >= num`) and replace `tails[idx] = num` (or append if `num` extends the longest sequence).

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
