package graphs;

import java.util.*;

/**
 * ============================================================
 *  DAY 41 — Graph Foundations: Representations & Traversals
 * ============================================================
 *
 *  TOPICS:
 *   1. Graph Representation: Adjacency List (List<List<Integer>>)
 *   2. Graph BFS (Queue-based level exploration)
 *   3. Graph DFS (Recursion-based deep exploration)
 *   4. Multi-Component Traversal Support
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(V + E) for directed, O(V + 2E) for undirected.
 *   - Space Complexity: O(V) for visited array + Queue/Call Stack.
 * ============================================================
 */
public class GraphTraversals {

    // --------------------------------------------------------
    //  1. GRAPH BUILDER: Adjacency List for Undirected Graph
    // --------------------------------------------------------
    public static List<List<Integer>> buildUndirectedGraph(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u); // Undirected: bidirectional
        }
        return adj;
    }

    // --------------------------------------------------------
    //  2. BREADTH-FIRST SEARCH (BFS)
    // --------------------------------------------------------
    public List<Integer> bfsOfGraph(int V, List<List<Integer>> adj) {
        List<Integer> bfsOrder = new ArrayList<>();
        boolean[] visited = new boolean[V];

        // Multi-component support: loop through all vertices
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                Queue<Integer> queue = new LinkedList<>();
                visited[i] = true;
                queue.offer(i);

                while (!queue.isEmpty()) {
                    int node = queue.poll();
                    bfsOrder.add(node);

                    for (int neighbor : adj.get(node)) {
                        if (!visited[neighbor]) {
                            visited[neighbor] = true; // Mark visited upon enqueue!
                            queue.offer(neighbor);
                        }
                    }
                }
            }
        }
        return bfsOrder;
    }

    // --------------------------------------------------------
    //  3. DEPTH-FIRST SEARCH (DFS)
    // --------------------------------------------------------
    public List<Integer> dfsOfGraph(int V, List<List<Integer>> adj) {
        List<Integer> dfsOrder = new ArrayList<>();
        boolean[] visited = new boolean[V];

        // Multi-component support
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfsRecursive(i, adj, visited, dfsOrder);
            }
        }
        return dfsOrder;
    }

    private void dfsRecursive(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> dfsOrder) {
        visited[node] = true;
        dfsOrder.add(node);

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfsRecursive(neighbor, adj, visited, dfsOrder);
            }
        }
    }

    // --------------------------------------------------------
    //  MAIN — Manual verification
    // --------------------------------------------------------
    public static void main(String[] args) {
        GraphTraversals gt = new GraphTraversals();

        // Sample Graph:
        //       0
        //      / \
        //     1   2
        //    / \   \
        //   3   4   5
        int V = 6;
        int[][] edges = {
            {0, 1}, {0, 2},
            {1, 3}, {1, 4},
            {2, 5}
        };

        List<List<Integer>> adj = buildUndirectedGraph(V, edges);

        System.out.println("=== Graph BFS Traversal ===");
        System.out.println("BFS Order: " + gt.bfsOfGraph(V, adj));
        // Expected: [0, 1, 2, 3, 4, 5]

        System.out.println("\n=== Graph DFS Traversal ===");
        System.out.println("DFS Order: " + gt.dfsOfGraph(V, adj));
        // Expected: [0, 1, 3, 4, 2, 5]
    }
}
