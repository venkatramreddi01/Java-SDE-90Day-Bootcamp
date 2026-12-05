# Day 46 — Dijkstra's Shortest Path Algorithm

## 📌 1. Why BFS Fails & Dijkstra Succeeds

| Algorithm | Graph Type | Data Structure | Selection Rule |
| :--- | :--- | :--- | :--- |
| **Standard BFS** | Unweighted (all weights = 1) | `Queue` (FIFO) | Fewest hops first |
| **Dijkstra** | Weighted (**non-negative weights**) | **Min-Heap (`PriorityQueue`)** | **Smallest cumulative distance first** |
| **Bellman-Ford** | Weighted (**allows negative weights**) | Edge list relaxation ($V-1$ passes) | Relaxes all edges repeatedly |

---

## ⚙️ 2. The 4-Step Dijkstra Blueprint

1. **Weighted Adjacency List**: `List<List<int[]>> adj` where each item is `{neighbor, weight}`.
2. **`dist[]` Array**: Fill with `Integer.MAX_VALUE`, set `dist[src] = 0`.
3. **Min-Heap (`PriorityQueue<int[]>`)**: Store `{distance, node}` ordered by `Integer.compare(a[0], b[0])`.
4. **Pop & Relax**:
   - **Stale Entry Guard**: `if (d > dist[u]) continue;`
   - **Relaxation**: If `d + weight < dist[v]`, update `dist[v] = d + weight` and push `{dist[v], v}`.

---

## ⚠️ 3. Two Classic Interview Questions

1. **Why is `if (d > dist[u]) continue;` critical?**
   - Java's `PriorityQueue` has no efficient `decreaseKey()` operation.
   - When a shorter route to `v` is found, we push a fresh `{newDist, v}` entry while the older `{oldDist, v}` stays inside the heap.
   - Without `d > dist[u]`, popping the stale entry later would wastefully re-scan all neighbors of `v`.

2. **Why does Dijkstra fail with negative edge weights?**
   - Dijkstra assumes that once the minimum node `u` is popped, no future path through larger distances can ever become shorter than `dist[u]`.
   - A negative edge breaks this monotonicity assumption (`10 + (-8) = 2 < 5`).

---

## 📊 Complexity
- **Time Complexity**: $O((V + E) \log V)$ — at most $E$ relaxations pushing into a heap of size $\le E$, and $\log(V^2) = 2\log V$.
- **Space Complexity**: $O(V + E)$ for adjacency list, distance array, and heap.

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
