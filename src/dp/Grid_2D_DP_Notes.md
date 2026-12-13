# Day 51 — 2D Grid Dynamic Programming

## 📌 1. Why 2D Grid DP Works (No Dijkstra Needed)
- When movement is restricted to **Down or Right only**, you can never revisit a cell $\implies$ the grid forms a **Directed Acyclic Graph (DAG)**.
- Computing `dp[r][c]` row-by-row guarantees that both dependencies — **Above `(r - 1, c)`** and **Left `(r, c - 1)`** — are already finalized!

---

## 🤖 2. Unique Paths (LC 62) & Minimum Path Sum (LC 64)

| Problem | State `dp[r][c]` | Base Cases (Row 0 & Col 0) | Recurrence |
| :--- | :--- | :--- | :--- |
| **Unique Paths (LC 62)** | Distinct paths to reach `(r, c)` | `dp[0][c] = 1`, `dp[r][0] = 1` | `dp[r][c] = dp[r - 1][c] + dp[r][c - 1]` |
| **Min Path Sum (LC 64)** | Min cost to reach `(r, c)` | Cumulative prefix sums along Row 0 & Col 0 | `dp[r][c] = grid[r][c] + min(dp[r - 1][c], dp[r][c - 1])` |

---

## ⚡ 3. Rolling-Row Space Optimization ($O(M \times N) \rightarrow O(N)$)

Because each row `r` only depends on row `r - 1` (same column `c`) and the current row `r` (previous column `c - 1`):
```java
dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
//                           ↑ Above   ↑ Left
```
- Before assignment, `dp[c]` holds the value from the **previous row (Above)**.
- `dp[c - 1]` has already been updated during the current row iteration (**Left**).
- Total space drops from $O(M \times N)$ to **$O(N)$** (or even $O(\min(M, N))$ if looping over the smaller dimension!).

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
