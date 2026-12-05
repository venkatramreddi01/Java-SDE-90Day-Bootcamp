package graphs;

import java.util.*;

/**
 * ============================================================
 *  DAY 46 — Shortest Path in Weighted Graphs: Dijkstra
 * ============================================================
 *
 *  PROBLEM: LeetCode 743 — Network Delay Time
 *
 *  CORE PATTERN:
 *   Weighted Adjacency List (neighbor, weight) + Min-Heap PriorityQueue
 *   always expanding the closest unfinalized node first.
 *
 *  LIMITATION:
 *   Requires NON-NEGATIVE edge weights (fails on negative edges).
 *
 *  COMPLEXITY:
 *   - Time Complexity : O((V + E) log V) using binary Min-Heap
 *   - Space Complexity: O(V + E) for adjacency list, dist[], and heap
 * ============================================================
 */
public class DijkstraShortestPath {

    // --------------------------------------------------------
    //  LC 743: Network Delay Time (Nodes 1 to n, Source k)
    // --------------------------------------------------------
    public int networkDelayTime(int[][] times, int n, int k) {
        // Step 1: Build weighted directed adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int weight = edge[2];
            adj.get(u).add(new int[]{v, weight});
        }

        // Step 2: Distance array initialized to infinity, source = 0
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Step 3: Min-Heap storing {distanceSoFar, node}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );
        minHeap.offer(new int[]{0, k});

        // Step 4: Greedy expansion + Edge Relaxation
        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int d = curr[0];
            int u = curr[1];

            // Stale entry guard: skip outdated paths
            if (d > dist[u]) continue;

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int weight = edge[1];

                if (d + weight < dist[v]) {
                    dist[v] = d + weight;
                    minHeap.offer(new int[]{dist[v], v});
                }
            }
        }

        // Step 5: Answer is the max shortest distance across nodes 1..n
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1; // At least one node is unreachable
            }
            maxTime = Math.max(maxTime, dist[i]);
        }
        return maxTime;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        DijkstraShortestPath solver = new DijkstraShortestPath();

        // Test 1: LC 743 Standard Example
        // 2 -> 1 (1), 2 -> 3 (1), 3 -> 4 (1), start k = 2
        int[][] times1 = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        System.out.println("=== LC 743: Network Delay Time ===");
        System.out.println("Test 1 (Expect 2): " + solver.networkDelayTime(times1, 4, 2));

        // Test 2: Shortcut path overrides heavy direct edge
        // 1 -> 2 (10), 1 -> 3 (2), 3 -> 2 (3) => dist[2] should be 5
        int[][] times2 = {{1, 2, 10}, {1, 3, 2}, {3, 2, 3}};
        System.out.println("Test 2 Shortcut (Expect 5): " + solver.networkDelayTime(times2, 3, 1));

        // Test 3: Unreachable node -> Expect -1
        int[][] times3 = {{1, 2, 1}};
        System.out.println("Test 3 Unreachable (Expect -1): " + solver.networkDelayTime(times3, 2, 2));
    }
}
