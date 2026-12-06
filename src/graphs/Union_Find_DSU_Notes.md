# Day 47 — Disjoint Set Union (Union-Find / DSU)

## 📌 1. When to Use Union-Find (DSU)
Use DSU whenever an **undirected graph** asks about:
- **Dynamic connectivity** ("Are `u` and `v` in the same group?")
- **Cycle detection as edges arrive** (e.g., **LC 684 — Redundant Connection**)
- **Minimum Spanning Tree** (Kruskal's Algorithm)
- **Counting connected components dynamically** (e.g., **LC 323**)

---

## ⚡ 2. The Two Essential Optimizations

| Optimization | Where | Code | Why It Matters |
| :--- | :--- | :--- | :--- |
| **Path Compression** | Inside `find(x)` | `return parent[x] = find(parent[x]);` | Flattens tree paths so future lookups take $O(1)$ jumps |
| **Union by Rank** | Inside `union(u, v)` | Attach smaller `rank` root under larger `rank` root | Prevents skewed $O(N)$ chains; height only grows on rank ties |

Together, each `find()` and `union()` takes **$O(\alpha(N))$** amortized time (Inverse Ackermann function — practically constant $\le 4$ operations for any real-world input).

---

## 🔗 3. LC 684 — Redundant Connection Logic
1. Initialize `UnionFind` of size `n + 1` (since nodes are 1-indexed `1..n`).
2. Iterate through `edges` in order:
   - Call `uf.union(u, v)`.
   - If `union` returns `false` (`find(u) == find(v)` already!), then `u` and `v` are already connected via another path $\implies$ `[u, v]` is the redundant cycle-forming edge!

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
