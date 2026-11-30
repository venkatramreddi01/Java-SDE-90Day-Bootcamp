# Day 41 — Graph Foundations: Representations & Traversals

## 📌 1. Graph Representations: Matrix vs List

| Metric | Adjacency Matrix (`int[][]`) | Adjacency List (`List<List<Integer>>`) |
| :--- | :--- | :--- |
| **Space Complexity** | $O(V^2)$ (Heavy & rigid) | **$O(V + E)$** (Optimal & scalable) |
| **Edge Lookup $(u, v)$** | $O(1)$ | $O(\text{degree}(u))$ |
| **Find All Neighbors** | $O(V)$ (must scan entire row) | **$O(\text{degree}(u))$** (direct iteration) |
| **Industry Usage** | Dense graphs ($E \approx V^2$) | **Sparse graphs (99% of interviews)** |

---

## ⚡ 2. BFS vs DFS Mental Blueprint

### Graph BFS (Breadth-First Search)
- **Tool**: `Queue<Integer>` (FIFO).
- **Core Insight**: Explores vertices in increasing order of distance from source.
- **Critical Trap**: Mark `visited[neighbor] = true` **immediately when offering** to the queue. Never delay until polling!
- **Primary Use**: Shortest path in unweighted graphs.

### Graph DFS (Depth-First Search)
- **Tool**: Recursion / Call Stack (LIFO).
- **Core Insight**: Explores as far along each branch as possible before backtracking.
- **Primary Use**: Topological Sort, Cycle Detection, Connected Components, Path Finding.

---

## 🔄 3. The Universal Multi-Component Pattern

Real-world graphs are not always connected! A graph can have multiple isolated islands (components).

Always wrap traversals with this outer loop:
```java
boolean[] visited = new boolean[V];
for (int i = 0; i < V; i++) {
    if (!visited[i]) {
        bfs(i); // or dfs(i)
    }
}
```

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
