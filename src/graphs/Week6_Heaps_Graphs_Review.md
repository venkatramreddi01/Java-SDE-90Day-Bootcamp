# 🔥 Week 6 Master Review & Interview Cheatsheet: Heaps & Graph Foundations

> **Week 6 Milestone Complete** | Assessment Quiz Score: **5 / 5 (100%)**
> **Key Patterns Mastered**: Min/Max-Heaps (`PriorityQueue`), Custom Comparators, Top-K Paradox, Multi-Way Merge (LC 23 Hard), Greedy Task Scheduling (LC 621), Two-Heaps Streaming Median (LC 295 Hard), Graph Representations, Graph BFS/DFS, and Undirected/Directed Cycle Detection.

---

## 📌 Part 1: Heap / PriorityQueue Pattern Matrix

| Problem Type | Optimal Heap Setup | Key Trick / Formula | Complexity |
| :--- | :--- | :--- | :--- |
| **K-th Largest / Top-K Frequent** (LC 215, 347) | **Min-Heap** of size $K$ | Evict smallest when `pq.size() > k`; root (`peek()`) is K-th largest | $O(N \log K)$ time, $O(K)$ space |
| **K-th Smallest / K Closest Points** (LC 973) | **Max-Heap** of size $K$ | Use `Integer.compare(d2, d1)` on $x^2 + y^2$ to prevent overflow & skip `sqrt` | $O(N \log K)$ time, $O(K)$ space |
| **Merge k Sorted Lists** (LC 23 — Hard) | **Min-Heap** of size $\le k$ | Seed with $k$ list heads; `poll()` smallest & push `smallest.next` | $O(N \log k)$ time, $O(k)$ space |
| **CPU Task Scheduler** (LC 621) | **Max-Heap** or **Math Framing** | Most frequent task dictates frame slots: `(maxFreq - 1) * (n + 1) + maxCount` | $O(N)$ time, $O(1)$ space |
| **Streaming Median** (LC 295 — Hard) | **Two Heaps** (`maxHeap` + `minHeap`) | `maxHeap` = lower half, `minHeap` = upper half; 3-step invariant balancing | $O(\log N)$ insert, $O(1)$ query |

---

## 📌 Part 2: Graph Foundations & Cycle Detection Matrix

| Scenario / Problem | Technique | Core Rule / Trap | Complexity |
| :--- | :--- | :--- | :--- |
| **Sparse Graph Storage** | **Adjacency List** (`List<List<Integer>>`) | Avoid Matrix $O(V^2)$ memory blowup on large $V$ | $O(V + E)$ space |
| **Graph BFS / Multi-Component** | **Queue + Outer Loop** | Mark `visited[nb] = true` **on enqueue** (prevents duplicate pushes) | $O(V + E)$ time, $O(V)$ space |
| **Undirected Cycle (DFS/BFS)** | **Parent Tracking** (`{node, parent}`) | Cycle if `visited[nb] && nb != parent` | $O(V + 2E)$ time, $O(V)$ space |
| **Directed Cycle (DFS)** | **`visited[]` + `pathVisited[]`** | Cycle if `visited[nb] && pathVisited[nb]`; **reset `pathVisited[node] = false`** on return | $O(V + E)$ time, $O(V)$ space |
| **Directed Cycle (BFS / LC 207)** | **Kahn's Algorithm (`inDegree[]`)** | Start with `inDegree == 0`; cycle exists if `processedCount != V` | $O(V + E)$ time, $O(V)$ space |

---

## 🧠 Critical Interview Guardrails

1. **Java Overflow Trap in Comparators**: Never use `(a, b) -> b - a` when numbers or squared distances can exceed `Integer.MAX_VALUE / 2`. Always use `Integer.compare(b, a)` or `Collections.reverseOrder()`.
2. **Integer Division Trap in Median**: `(a + b) / 2` truncates decimals in Java; always divide by `2.0` (or `2d`).
3. **Graph BFS Duplication Bug**: Marking `visited[node] = true` after `queue.poll()` causes diamond-shaped paths to enqueue the same node multiple times. Always mark `visited` when calling `queue.offer()`.
4. **Directed vs Undirected Cycle Mistake**: Parent tracking fails on directed DAGs (`0->1->2`, `0->2`). Directed cycles require tracking the *active recursion path* (`pathVisited[]`) or topological in-degrees.

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
