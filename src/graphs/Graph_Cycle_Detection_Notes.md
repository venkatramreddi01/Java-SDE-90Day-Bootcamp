# Day 42 — Cycle Detection in Undirected & Directed Graphs

## 📌 1. Why Undirected vs Directed Differ

| Feature | Undirected Graph | Directed Graph |
| :--- | :--- | :--- |
| **Edge Meaning** | Two-way (`u <-> v`) | One-way (`u -> v`) |
| **DFS Detection Rule** | `visited[neighbor] && neighbor != parent` | `visited[neighbor] && pathVisited[neighbor]` |
| **BFS Detection Rule** | Queue stores `{node, parent}`; `visited[nb] && nb != parent` | **Kahn's Algorithm** (`inDegree[]`); cycle if `processedCount != V` |
| **Key Trap** | Forgetting `parent` flags every single edge `u - v` as a cycle | Using undirected rule on a DAG (`0->1->2`, `0->2`) gives false positive |

---

## 🔁 2. Undirected Cycle Detection (Parent Tracking)

- Whenever you traverse `u -> v`, `u` is `v`'s **parent**.
- Because undirected edges exist in both directions, `v` will always see `u` in its adjacency list.
- Ignore `neighbor == parent`. If you hit **any other** already-visited node, two distinct paths collided $\implies$ **Cycle!**

---

## ➡️ 3. Directed Cycle Detection (`pathVisited[]` Backtracking)

```java
visited[node] = true;
pathVisited[node] = true;      // CHOOSE: add to active recursion path

for (int nb : adj.get(node)) {
    if (!visited[nb]) {
        if (dfs(nb, ...)) return true;
    } else if (pathVisited[nb]) {
        return true;           // Back-edge to active ancestor!
    }
}

pathVisited[node] = false;     // UNCHOOSE: remove when backtracking!
```

*Why `pathVisited[node] = false`?*
Once a node finishes exploring all outgoing paths without finding a cycle, it is **safe**. Future paths reaching that same node (like `0 -> 2` after `0 -> 1 -> 2`) should NOT mistake it for a cycle.

---

## 🎓 4. Kahn's Algorithm (BFS Topological Sort — LeetCode 207)

1. Compute `inDegree[i]` (number of incoming edges) for every node.
2. Push all nodes with `inDegree == 0` into a Queue.
3. Pop each node, increment `processedCount`, and decrement `inDegree[neighbor]` for all neighbors. Whenever a neighbor drops to `0`, enqueue it.
4. **Cycle Check**:
   - In a **DAG**, every node eventually hits `inDegree == 0` $\implies$ `processedCount == V`.
   - In a **Cyclic Graph**, nodes inside the cycle depend on each other forever, so their `inDegree` never reaches `0` $\implies$ `processedCount < V`!

---

## 📊 Complexity Analysis

- **Time Complexity**: $O(V + E)$ for directed / $O(V + 2E)$ for undirected across all 4 methods.
- **Space Complexity**: $O(V)$ for `visited[]`, `pathVisited[]` / `inDegree[]`, and recursion stack or queue.

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
