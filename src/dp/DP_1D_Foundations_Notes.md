# Day 48 — Dynamic Programming (1D DP Foundations)

## 📌 1. What Is Dynamic Programming?
> **DP = Recursion + Caching Overlapping Subproblems**

When a recursive tree solves the exact same subproblem multiple times (e.g. `ways(2)` inside `ways(5)`), storing the result once drops complexity from exponential $O(2^N)$ to linear $O(N)$.

---

## 🧭 2. The 4-Step DP Framework
1. **Define State**: What does `dp[i]` represent in plain English?
2. **Recurrence Relation**: How do smaller states combine into `dp[i]`?
3. **Base Cases**: What are the trivial starting values (`dp[0]`, `dp[1]`)?
4. **Space Optimization**: If `dp[i]` only depends on `dp[i - 1]` and `dp[i - 2]`, replace the array with two variables (`prev1`, `prev2`) $\rightarrow$ **$O(1)$ space**.

---

## 🔄 3. Memoization vs Tabulation vs Space-Optimized

| Approach | Direction | Time | Space | Pros / Cons |
| :--- | :--- | :--- | :--- | :--- |
| **Top-Down Memoization** | `n` $\rightarrow$ `0` (Recursive) | $O(N)$ | $O(N)$ array + $O(N)$ call stack | Easy to write from recursion; risks `StackOverflowError` for very large $N$ |
| **Bottom-Up Tabulation** | `0` $\rightarrow$ `n` (Iterative) | $O(N)$ | $O(N)$ array | Zero recursion overhead; safe for large $N$ |
| **Rolling Variables** | `0` $\rightarrow$ `n` (Iterative) | $O(N)$ | **$O(1)$** | Optimal interview solution when dependency window is fixed |

### ⚠️ Classic Memoization Trap: Sentinel Value (`-1` vs `0`)
In **House Robber (LC 198)**, a house can hold `$0` (`nums = [0, 0, 0]`).
If you use `memo[i] != 0` to check for cache hits, `$0` results are never cached and time degrades to $O(2^N)$!
**Always initialize `Arrays.fill(memo, -1)`** whenever `0` is a valid answer!

---

## 🏠 4. The Pick vs Skip Pattern (House Robber — LC 198)
At index `i`, decide between two mutually exclusive choices:
- **Pick `i`**: `nums[i] + dp[i - 2]` (cannot pick `i - 1`)
- **Skip `i`**: `dp[i - 1]`
$$\text{dp}[i] = \max(\text{dp}[i - 1], \; \text{nums}[i] + \text{dp}[i - 2])$$

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
