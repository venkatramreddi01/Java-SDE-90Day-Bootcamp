package graphs;

import java.util.Arrays;

/**
 * ============================================================
 *  DAY 47 — Disjoint Set Union (Union-Find / DSU)
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 684 — Redundant Connection
 *   2. Bonus: LC 323 — Number of Connected Components in an Undirected Graph
 *
 *  OPTIMIZATIONS:
 *   1. Path Compression (in find): flattens parent pointers directly to root.
 *   2. Union by Rank (in union)  : attaches shorter tree under taller tree.
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(E * alpha(N)) ~ O(E) amortized (nearly O(1) per op)
 *   - Space Complexity: O(N) for parent[] and rank[] arrays
 * ============================================================
 */
public class DisjointSetUnion {

    // --------------------------------------------------------
    //  REUSABLE DSU / UNION-FIND DATA STRUCTURE
    // --------------------------------------------------------
    static class UnionFind {
        private final int[] parent;
        private final int[] rank;
        private int components;

        public UnionFind(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            this.components = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i; // Initially, every node is its own root leader
            }
        }

        // Find ultimate root with Path Compression
        public int find(int x) {
            if (parent[x] == x) {
                return x;
            }
            return parent[x] = find(parent[x]);
        }

        // Union by Rank: returns true if merged, false if already connected (cycle!)
        public boolean union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);

            // Already in the same component -> adding this edge forms a cycle!
            if (rootU == rootV) {
                return false;
            }

            // Attach shorter tree underneath taller tree
            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++; // Height grows by 1 only when ranks tie
            }

            components--;
            return true;
        }

        public int getComponents() {
            return components;
        }
    }

    // --------------------------------------------------------
    //  1. LC 684: Redundant Connection (Nodes 1 to N)
    // --------------------------------------------------------
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        // Allocate n + 1 so 1-indexed nodes (1..n) map directly
        UnionFind uf = new UnionFind(n + 1);

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // If u and v already share the same root, this edge creates a cycle!
            if (!uf.union(u, v)) {
                return edge;
            }
        }
        return new int[0];
    }

    // --------------------------------------------------------
    //  2. BONUS (LC 323): Count Connected Components (Nodes 0 to n-1)
    // --------------------------------------------------------
    public int countComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        for (int[] edge : edges) {
            uf.union(edge[0], edge[1]);
        }
        return uf.getComponents();
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        DisjointSetUnion solver = new DisjointSetUnion();

        // Test 1: LC 684 — [[1,2], [1,3], [2,3]] -> Expect [2, 3]
        int[][] edges1 = {{1, 2}, {1, 3}, {2, 3}};
        System.out.println("=== LC 684: Redundant Connection ===");
        System.out.println("Test 1 (Expect [2, 3]): " + Arrays.toString(solver.findRedundantConnection(edges1)));

        // Test 2: LC 684 — [[1,2], [2,3], [3,4], [1,4], [1,5]] -> Expect [1, 4]
        int[][] edges2 = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        System.out.println("Test 2 (Expect [1, 4]): " + Arrays.toString(solver.findRedundantConnection(edges2)));

        // Test 3: LC 323 — 5 nodes, 3 edges -> 2 components ({0,1,2} and {3,4})
        int[][] compEdges = {{0, 1}, {1, 2}, {3, 4}};
        System.out.println("\n=== LC 323: Connected Components ===");
        System.out.println("Components (Expect 2): " + solver.countComponents(5, compEdges));
    }
}
