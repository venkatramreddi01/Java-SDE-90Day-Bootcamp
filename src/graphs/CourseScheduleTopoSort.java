package graphs;

import java.util.*;

/**
 * ============================================================
 *  DAY 44 — Topological Sort: Course Schedule I & II
 * ============================================================
 *
 *  PROBLEMS:
 *   1. LeetCode 207 — Course Schedule I  (Can finish all courses?)
 *   2. LeetCode 210 — Course Schedule II (Return valid topological order)
 *
 *  EDGE CONVENTION:
 *   prerequisites[i] = [course, prereq] -> Directed Edge: prereq -> course
 *   (You must finish `prereq` BEFORE taking `course`)
 *
 *  APPROACHES:
 *   - Method A: Kahn's Algorithm (BFS with inDegree[] queue)
 *   - Method B: DFS Post-Order + Stack with 3-state cycle detection
 *               (0 = unvisited, 1 = visiting/on-path, 2 = completely safe)
 *
 *  COMPLEXITY:
 *   - Time Complexity : O(V + E)
 *   - Space Complexity: O(V + E) for adjacency list + O(V) auxiliary
 * ============================================================
 */
public class CourseScheduleTopoSort {

    // --------------------------------------------------------
    //  HELPER: Build Directed Graph (prereq -> course)
    // --------------------------------------------------------
    private List<List<Integer>> buildGraph(int numCourses, int[][] prerequisites, int[] inDegree) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            adj.get(prereq).add(course); // prereq -> course
            if (inDegree != null) {
                inDegree[course]++;
            }
        }
        return adj;
    }

    // --------------------------------------------------------
    //  1. LC 207: Course Schedule I (Kahn's BFS)
    // --------------------------------------------------------
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        return findOrderBFS(numCourses, prerequisites).length == numCourses;
    }

    // --------------------------------------------------------
    //  2. LC 210: Course Schedule II — Method A: Kahn's BFS
    // --------------------------------------------------------
    public int[] findOrderBFS(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adj = buildGraph(numCourses, prerequisites, inDegree);

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i); // No prerequisites left -> ready to take!
            }
        }

        int[] order = new int[numCourses];
        int idx = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order[idx++] = curr;

            for (int nextCourse : adj.get(curr)) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0) {
                    queue.offer(nextCourse);
                }
            }
        }

        // If idx != numCourses, a cycle prevented taking all courses
        return idx == numCourses ? order : new int[0];
    }

    // --------------------------------------------------------
    //  3. LC 210: Course Schedule II — Method B: DFS + Stack
    //
    //  3-State Array:
    //   0 = Unvisited
    //   1 = Visiting (currently on active recursion stack -> cycle if seen!)
    //   2 = Visited / Safe (all descendants already finished & pushed)
    // --------------------------------------------------------
    public int[] findOrderDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = buildGraph(numCourses, prerequisites, null);
        int[] state = new int[numCourses];
        Deque<Integer> stack = new ArrayDeque<>(); // Post-order LIFO stack

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (hasCycleDFS(i, adj, state, stack)) {
                    return new int[0]; // Cycle found -> no topological order exists
                }
            }
        }

        // Pop from stack to produce valid topological order
        int[] order = new int[numCourses];
        int idx = 0;
        while (!stack.isEmpty()) {
            order[idx++] = stack.pop();
        }
        return order;
    }

    private boolean hasCycleDFS(int node, List<List<Integer>> adj,
                                int[] state, Deque<Integer> stack) {
        state[node] = 1; // CHOOSE: mark as currently visiting on active path

        for (int nextCourse : adj.get(node)) {
            if (state[nextCourse] == 1) {
                return true; // Back-edge to an active ancestor -> CYCLE!
            }
            if (state[nextCourse] == 0) {
                if (hasCycleDFS(nextCourse, adj, state, stack)) {
                    return true;
                }
            }
        }

        state[node] = 2;    // UNCHOOSE / COMPLETE: mark safe
        stack.push(node);   // POST-ORDER: push AFTER all dependents are pushed
        return false;
    }

    // --------------------------------------------------------
    //  MAIN — Verification Tests
    // --------------------------------------------------------
    public static void main(String[] args) {
        CourseScheduleTopoSort solver = new CourseScheduleTopoSort();

        // Test 1: Valid DAG (4 courses)
        // [1,0], [2,0], [3,1], [3,2] -> 0 must come first, then 1 & 2, then 3
        int[][] prereqs1 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        System.out.println("=== LC 207 / 210 Valid DAG ===");
        System.out.println("Can finish (Expect true): " + solver.canFinish(4, prereqs1));
        System.out.println("BFS Order (Kahn): " + Arrays.toString(solver.findOrderBFS(4, prereqs1)));
        System.out.println("DFS Order (Stack): " + Arrays.toString(solver.findOrderDFS(4, prereqs1)));

        // Test 2: Cyclic Dependency (0 -> 1 -> 0)
        int[][] prereqsCycle = {{1, 0}, {0, 1}};
        System.out.println("\n=== LC 207 / 210 Cycle Test ===");
        System.out.println("Can finish (Expect false): " + solver.canFinish(2, prereqsCycle));
        System.out.println("BFS Order (Expect []): " + Arrays.toString(solver.findOrderBFS(2, prereqsCycle)));
        System.out.println("DFS Order (Expect []): " + Arrays.toString(solver.findOrderDFS(2, prereqsCycle)));
    }
}
