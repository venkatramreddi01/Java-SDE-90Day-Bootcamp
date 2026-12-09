# 🔥 Week 7 Master Review & Interview Cheatsheet: Advanced Graphs & 1D DP

> **Day 50 / 90 Milestone Complete** | Week 7 Assessment Score: **5 / 5 (100%)**
> **Key Patterns Mastered**: Topological Sort (Kahn's BFS & 3-State DFS Stack), 2D Grid Graphs & Multi-Source BFS, Dijkstra's Shortest Path, Union-Find (DSU), and 1D Dynamic Programming (Memoization, Tabulation, Space Optimization, Coin Change, LIS).

---

## 📌 Part 1: Advanced Graph Pattern Matrix

| Pattern / Problem | Core Technique | Critical Trap / Guard | Complexity |
| :--- | :--- | :--- | :--- |
| **Topological Sort** (LC 207, 210) | Kahn's BFS (`inDegree[]`) OR 3-State DFS + Stack | `[course, prereq]` $\implies$ edge **`prereq -> course`**; `state == 1` is cycle, `state == 2` is safe | $O(V + E)$ time, $O(V + E)$ space |
| **2D Grid Components** (LC 200) | DFS / BFS Flood Fill with `DIRS` 4-way array | Check bounds before reading cell; sink `'1'` $\rightarrow$ `'0'` (or use `visited[][]`) | $O(R \cdot C)$ time & space |
| **Multi-Source BFS** (LC 994) | Seed ALL sources at $t=0$; level-order waves | Return `0` if `freshCount == 0`; increment `minutes++` ONLY if `rottedAny == true` | $O(R \cdot C)$ time & space |
| **Weighted Shortest Path** (LC 743) | Dijkstra + Min-Heap `{dist, node}` | Add stale guard `if (d > dist[u]) continue;`; fails on **negative weights** (use Bellman-Ford) | $O((V + E) \log V)$ time, $O(V + E)$ space |
| **Dynamic Connectivity / Cycle** (LC 684) | Union-Find (DSU): Path Compression + Union by Rank | If `find(u) == find(v)` before union $\implies$ edge forms a cycle! | $O(E \cdot \alpha(N)) \approx O(E)$ time, $O(N)$ space |

---

## 📌 Part 2: 1D Dynamic Programming Pattern Matrix

| Problem / Pattern | State Definition `dp[i]` | Recurrence Relation | Key Guard / Optimization |
| :--- | :--- | :--- | :--- |
| **Climbing Stairs** (LC 70) | Distinct ways to reach step `i` | `dp[i] = dp[i - 1] + dp[i - 2]` | Optimize to $O(1)$ space with `prev1, prev2` |
| **House Robber** (LC 198 — Pick vs Skip) | Max loot from houses `0..i` | `dp[i] = max(dp[i - 1], nums[i] + dp[i - 2])` | Fill `memo` with **`-1`** (not `0`), optimize to $O(1)$ space |
| **Coin Change** (LC 322 — Unbounded Target) | Min coins to sum to `i` | `dp[i] = min(dp[i], 1 + dp[i - coin])` | Fill with **`amount + 1`** (avoids `1 + MAX_VALUE` overflow!) |
| **LIS** (LC 300 — Ending at `i`) | Length of LIS ending at `i` | `dp[i] = max(dp[i], dp[j] + 1)` if `nums[j] < nums[i]` | Return **`max(dp)`**, NOT `dp[n-1]`; $O(N \log N)$ via `tails[]` + Binary Search |

---

## 🧠 The 4-Step DP Interview Habit

1. **Define State**: What does `dp[i]` mean in one clear sentence?
2. **Write Recurrence**: How do smaller states feed `dp[i]`? (Pick vs Skip, Try all coins, Extend previous `j < i`).
3. **Set Base Cases & Safe Sentinels**: `dp[0]`, `Arrays.fill(memo, -1)`, or `amount + 1`.
4. **Optimize Space**: Check if `dp[i]` only needs the previous 1–2 states (`prev1, prev2`) to drop $O(N) \rightarrow O(1)$!

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
