# Day 53 — 0/1 Knapsack Pattern: Partition & Target Sum

## 📌 1. Why the Inner Loop Runs BACKWARD in 1D 0/1 Knapsack
When compressing a 2D 0/1 Knapsack table (`dp[i][s]`) down to a 1D array (`dp[s]`):
- **Forward loop (`s = num` $\rightarrow$ `target`)** = **Unbounded Knapsack** (Coin Change LC 322): `dp[s - num]` already includes the current item, so the item gets reused multiple times.
- **Backward loop (`s = target` $\rightarrow$ `num`)** = **0/1 Knapsack** (LC 416, LC 494): `dp[s - num]` has NOT been modified in this iteration yet, so it still holds the previous row's value $\implies$ each item is used **at most once**.

---

## ⚖️ 2. Partition Equal Subset Sum (LC 416)
1. Compute `totalSum`. If `totalSum % 2 != 0`, return `false`.
2. Target becomes `totalSum / 2`.
3. `boolean[] dp` with `dp[0] = true`.
4. `dp[s] = dp[s] || dp[s - num]` (backward!).

---

## ➕➖ 3. Target Sum (LC 494) — Algebraic Reduction
Partition `nums` into positive-signed subset $P$ and negative-signed subset $N$:
$$\text{sum}(P) - \text{sum}(N) = \text{target}$$
$$\text{sum}(P) + \text{sum}(N) = \text{totalSum}$$
Adding both gives:
$$\text{sum}(P) = \frac{\text{totalSum} + \text{target}}{2}$$

### Edge Guards Before Running DP:
- `Math.abs(target) > totalSum` $\rightarrow$ return `0`
- `(totalSum + target) % 2 != 0` $\rightarrow$ return `0`

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
