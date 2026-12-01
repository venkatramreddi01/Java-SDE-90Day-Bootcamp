package graphs;

import java.util.*;

/**
 * ============================================================
 *  DAY 42 — Cycle Detection in Undirected & Directed Graphs
 * ============================================================
 *
 *  PATTERNS COVERED:
 *   1. Undirected Graph Cycle (DFS with parent tracking)
 *   2. Undirected Graph Cycle (BFS with {node, parent} pairs)
 *   3. Directed Graph Cycle   (DFS with visited[] + pathVisited[])
 *   4. Directed Graph Cycle   (BFS Kahn's Algorithm / In-Degree — LC 207)
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(V + 2E) undirected / O(V + E) directed
 *   - Space Complexity: O(V) for visited/pathVisited/inDegree + Queue/Stack
 * ============================================================
 */
public class GraphCycleDetection {

    // --------------------------------------------------------
    //  1. UNDIRECTED GRAPH CYCLE — DFS (Parent Tracking)
    //
    //  Rule: If we see a visited neighbor AND neighbor != parent,
    //        another path reached it -> CYCLE EXISTS!
    // --------------------------------------------------------
    public boolean hasCycleUndirectedDFS(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];

        // Multi-component loop
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfsUndirected(i, -1, adj, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfsUndirected(int node, int parent, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfsUndirected(neighbor, node, adj, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                // Visited before, and it's NOT where we just came from!
                return true;
            }
        }
        return false;
    }

    // --------------------------------------------------------
    //  2. UNDIRECTED GRAPH CYCLE — BFS (Queue of {node, parent})
    // --------------------------------------------------------
    public boolean hasCycleUndirectedBFS(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                Queue<int[]> queue = new LinkedList<>();
                visited[i] = true;
                queue.offer(new int[]{i, -1}); // {currentNode, parentNode}

                while (!queue.isEmpty()) {
                    int[] curr = queue.poll();
                    int node = curr[0];
                    int parent = curr[1];

                    for (int neighbor : adj.get(node)) {
                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            queue.offer(new int[]{neighbor, node});
                        } else if (neighbor != parent) {
                            return true; // Two BFS wavefronts collided!
                        }
                    }
                }
            }
        }
        return false;
    }

    // --------------------------------------------------------
    //  3. DIRECTED GRAPH CYCLE — DFS (visited[] + pathVisited[])
    //
    //  Rule: Cycle exists ONLY if a neighbor is visited AND is
    //        still on the CURRENT recursion path (pathVisited == true).
    //        Must unmark pathVisited[node] = false when backtracking!
    // --------------------------------------------------------
    public boolean hasCycleDirectedDFS(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];
        boolean[] pathVisited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfsDirected(i, adj, visited, pathVisited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfsDirected(int node, List<List<Integer>> adj,
                                boolean[] visited, boolean[] pathVisited) {
        // CHOOSE: mark visited globally AND on current active path
        visited[node] = true;
        pathVisited[node] = true;

        // EXPLORE: check all outgoing edges
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfsDirected(neighbor, adj, visited, pathVisited)) {
                    return true;
                }
            } else if (pathVisited[neighbor]) {
                // Back-edge to an active ancestor on the current path -> CYCLE!
                return true;
            }
        }

        // UNCHOOSE (Backtrack): leaving this path, so remove from active stack
        pathVisited[node] = false;
        return false;
    }

    // --------------------------------------------------------
    //  4. DIRECTED GRAPH CYCLE — BFS Kahn's Algorithm (LC 207)
    //
    //  In-degree = number of incoming prerequisites for a node.
    //  Nodes with inDegree == 0 have no dependencies -> safe to process.
    //  If total processed nodes < V, remaining nodes are stuck in a cycle!
    // --------------------------------------------------------
    public boolean hasCycleDirectedKahnBFS(int V, List<List<Integer>> adj) {
        int[] inDegree = new int[V];
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                inDegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int processedCount = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            processedCount++;

            for (int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // If we couldn't process all V nodes, a cycle blocked them!
        return processedCount != V;
    }

    // --------------------------------------------------------
    //  HELPER — Build Directed Graph Adjacency List
    // --------------------------------------------------------
    public static List<List<Integer>> buildDirectedGraph(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]); // One-way edge: u -> v
        }
        return adj;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        GraphCycleDetection solver = new GraphCycleDetection();

        // Test 1: Undirected Graph WITH Cycle (0-1-2-0)
        int V1 = 4;
        int[][] uEdgesCycle = {{0, 1}, {1, 2}, {2, 0}, {2, 3}};
        List<List<Integer>> uAdjCycle = GraphTraversals.buildUndirectedGraph(V1, uEdgesCycle);
        System.out.println("Undirected Cycle DFS (Expect true): " + solver.hasCycleUndirectedDFS(V1, uAdjCycle));
        System.out.println("Undirected Cycle BFS (Expect true): " + solver.hasCycleUndirectedBFS(V1, uAdjCycle));

        // Test 2: Undirected Tree / No Cycle (0-1, 1-2, 2-3)
        int[][] uEdgesNoCycle = {{0, 1}, {1, 2}, {2, 3}};
        List<List<Integer>> uAdjNoCycle = GraphTraversals.buildUndirectedGraph(V1, uEdgesNoCycle);
        System.out.println("Undirected No Cycle DFS (Expect false): " + solver.hasCycleUndirectedDFS(V1, uAdjNoCycle));
        System.out.println("Undirected No Cycle BFS (Expect false): " + solver.hasCycleUndirectedBFS(V1, uAdjNoCycle));

        // Test 3: Directed DAG (0->1, 1->2, 0->2) — NO Cycle!
        int V3 = 3;
        int[][] dagEdges = {{0, 1}, {1, 2}, {0, 2}};
        List<List<Integer>> dagAdj = buildDirectedGraph(V3, dagEdges);
        System.out.println("\nDirected DAG DFS (Expect false): " + solver.hasCycleDirectedDFS(V3, dagAdj));
        System.out.println("Directed DAG Kahn BFS (Expect false): " + solver.hasCycleDirectedKahnBFS(V3, dagAdj));

        // Test 4: Directed Graph WITH Cycle (0->1, 1->2, 2->0)
        int[][] dCycleEdges = {{0, 1}, {1, 2}, {2, 0}};
        List<List<Integer>> dCycleAdj = buildDirectedGraph(V3, dCycleEdges);
        System.out.println("Directed Cycle DFS (Expect true): " + solver.hasCycleDirectedDFS(V3, dCycleAdj));
        System.out.println("Directed Cycle Kahn BFS (Expect true): " + solver.hasCycleDirectedKahnBFS(V3, dCycleAdj));
    }
}
