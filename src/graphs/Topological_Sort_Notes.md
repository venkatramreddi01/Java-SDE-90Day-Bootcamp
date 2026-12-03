# Day 44 — Topological Sort: Kahn's BFS & DFS Post-Order Stack

## 📌 Core Definition
A **Topological Sort** is a linear ordering of vertices in a **DAG (Directed Acyclic Graph)** such that for every directed edge $u \rightarrow v$, vertex $u$ appears before $v$ in the ordering.

- **Prerequisite Rule**: Only possible in a **Directed Acyclic Graph (DAG)**.
- **Non-Uniqueness**: Multiple valid topological orders can exist (e.g., independent nodes).

---

## ⚠️ The LeetCode Edge Direction Trap
In **Course Schedule I & II (LC 207 & 210)**, `[a, b]` means:
> *"To take course `a`, you must first complete `b`."*

Therefore:
- Directed Edge: **`b -> a`**
- Increment **`inDegree[a]++`** (NOT `inDegree[b]++`!)

---

## 🔄 Kahn's Algorithm (BFS) vs DFS Post-Order Stack

| Aspect | Kahn's Algorithm (BFS) | DFS + Stack (3-State Coloring) |
| :--- | :--- | :--- |
| **Core Mechanism** | `inDegree[]` + `Queue` | Post-Order DFS + `Deque` Stack |
| **How Cycle is Detected** | `processedCount != numCourses` | Seeing a neighbor with `state == 1` (visiting) |
| **Intuition** | Peel off nodes with 0 dependencies layer by layer | Push a node ONLY after all its dependents are pushed |
| **Lexicographical Order?** | Easy! Swap `Queue` with `PriorityQueue` | Harder to enforce |
| **Time / Space** | $O(V + E)$ / $O(V + E)$ | $O(V + E)$ / $O(V + E)$ |

---

## 🎨 3-State DFS Coloring Explained
Instead of maintaining two separate boolean arrays (`visited[]` and `pathVisited[]`), you can combine them cleanly into a single `int[] state`:
- `0` = **Unvisited** (never touched)
- `1` = **Visiting** (currently on the active recursion call stack $\rightarrow$ hitting a `1` means **CYCLE!**)
- `2` = **Visited / Safe** (completely explored and already pushed onto the stack)

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
