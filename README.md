# 🚀 Java SDE 90-Day Bootcamp

> **Goal**: Master Data Structures, Algorithms, Computer Science Fundamentals, and Enterprise Java Engineering to crack top product-based companies (Google, Microsoft, Amazon, Apple, Rippling, Meesho, etc.).
> **Progress**: **50 / 90 Days Completed** (Weeks 1–7 Core DSA, OS & DBMS Mastered — 100% Quiz Streaks in Weeks 5, 6 & 7!)

---

## 📂 Repository Structure

```text
Java-SDE-90Day-Bootcamp/
├── README.md
├── notes/
├── visualizer/               # Interactive Zero-Scroll Algorithm & Memory Visualizer
└── src/
    ├── collections/          # Java Memory Model, Equals & HashCode, Collections Framework
    ├── twopointers/          # Inward & Optimization Two Pointer Patterns
    ├── fastslow/             # Fast & Slow Pointers (Hare & Tortoise), Array Partitioning
    ├── slidingwindow/        # Fixed & Dynamic Sliding Window Patterns
    ├── hashmap/              # Prefix Sum + HashMap, Grouping, HashSet Sequences
    ├── matrix/               # 2D Matrix Rotation & Spiral Traversals
    ├── binarysearch/         # Rotated Binary Search & Binary Search on Answer
    ├── lru/                  # Thread-Safe Concurrent O(1) LRU Cache System
    ├── stack/                # Valid Parentheses, Min Stack, Monotonic Stack Patterns
    ├── queue/                # Two-Stack Queue & Sliding Window Maximum (Monotonic Deque)
    ├── os/                   # OS Scheduling, Memory Paging, Producer-Consumer Concurrency
    ├── dbms/                 # ACID, Normalization, SQL Joins, B+ Tree Indexing, 2PL
    ├── recursion/            # Call Stack Memory Model & Divide and Conquer
    ├── backtracking/         # Subsets, Permutations & Combination Sum Templates
    ├── trees/                # Binary Tree DFS/BFS, BST Validation, LCA & Tree Reconstruction
    ├── heaps/                # Min/Max-Heaps, Top-K, Merge k Lists, Task Scheduler, Two Heaps
    ├── graphs/               # Adjacency List, Cycle Detection, Topo Sort, Grids, Dijkstra, DSU
    └── dp/                   # 1D DP (Memoization, Tabulation, O(1) Space), Coin Change & LIS
```

---

## 📊 Progress Summary

### **Week 1: Core Fundamentals & Linear Patterns**
| Topic | Pattern | Problems Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Collections** | Memory & Equals Contract | `MemoryModelDemo` | - | - |
| **Two Pointers** | Inward Search | `TwoSumSorted`, `ValidPalindrome`, `ReverseString` | $O(N)$ | $O(1)$ |
| **Two Pointers** | Optimization / Search | `ContainerWithMostWater`, `ThreeSum` | $O(N)$, $O(N^2)$ | $O(1)$ |
| **Fast & Slow** | Array Partitioning | `MoveZeroes`, `RemoveDuplicates` | $O(N)$ | $O(1)$ |
| **Fast & Slow** | Cycle Detection | `LinkedListCycle` (Floyd's Algorithm) | $O(N)$ | $O(1)$ |
| **Sliding Window**| Fixed Size | `MaxAverageSubarray` | $O(N)$ | $O(1)$ |
| **Sliding Window**| Dynamic Size | `MinSubarraySum`, `LongestSubstringWithoutRepeating` | $O(N)$ | $O(K)$ |

### **Week 2: Advanced Search, Strings & Operating Systems**
| Topic | Pattern | Problems Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Prefix Sum** | State Tracking + Map | `SubarraySumEqualsK` (LeetCode 560) | $O(N)$ | $O(N)$ |
| **HashMap** | Key Sorting Categorization| `GroupAnagrams` (LeetCode 49) | $O(N \cdot K \log K)$ | $O(N \cdot K)$ |
| **HashSet** | Sequence-Start Detection | `LongestConsecutiveSequence` (LeetCode 128) | $O(N)$ | $O(N)$ |
| **Matrix** | Transpose + Reverse | `RotateImage` (LeetCode 48) | $O(N^2)$ | $O(1)$ |
| **Matrix** | 4-Boundary Shrinking | `SpiralMatrix` (LeetCode 54) | $O(M \times N)$ | $O(1)$ |
| **Binary Search**| Rotated Sorted Array | `SearchRotatedSortedArray` (LeetCode 33) | $O(\log N)$ | $O(1)$ |
| **Binary Search**| First & Last Boundary | `FirstAndLastPosition` (LeetCode 34) | $O(\log N)$ | $O(1)$ |
| **BS on Answer** | Search Space Reduction | `KokoEatingBananas` (LeetCode 875) | $O(N \log M)$ | $O(1)$ |
| **BS on Answer** | Capacity Minimization | `CapacityToShipPackages` (LeetCode 1011) | $O(N \log S)$ | $O(1)$ |
| **CS Core** | OS Fundamentals | Process vs Thread, Call Stack vs Heap, Concurrency | - | - |

### **Week 3: Stacks, Queues, Monotonic Deque & OS Concurrency**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Concurrency Project** | Doubly Linked List + HashMap | `LRUCache` (Thread-Safe In-Memory Cache) | $O(1)$ | $O(C)$ |
| **Stack** | LIFO / Auxiliary Min Tracking | `ValidParentheses` (LC 20), `MinStack` (LC 155) | $O(N)$, $O(1)$ | $O(N)$ |
| **Monotonic Stack** | Next Greater / Histogram | `NextGreaterElement` (LC 496), `DailyTemperatures` (LC 739), `LargestRectangleInHistogram` (LC 84) | $O(N)$ | $O(N)$ |
| **Queue & Deque** | Two-Stack Queue / Monotonic Deque | `MyQueue` (LC 232), `SlidingWindowMaximum` (LC 239) | $O(N)$ | $O(K)$ |
| **OS & Concurrency** | Scheduling, Memory, Synchronization | `ProducerConsumer` (`BlockingQueue`), `OS_Concepts_Notes` (Paging, Thrashing, Mutex/Semaphore) | - | - |

### **Week 4: DBMS, SQL, Recursion & Backtracking**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **DBMS Core** | ACID, Normalization, SQL, Indexing, 2PL | `DBMS_Concepts_Notes`, `SQL_Joins_Subqueries_Notes`, `DBMS_Indexing_Notes`, `DBMS_Transactions_Notes` | - | - |
| **Recursion** | Call Stack & Divide & Conquer | `RecursionBasics` (Fast Power `Pow(x, n)` - LC 50, Tree Recursion), `Recursion_Notes` | $O(\log N)$ | $O(\log N)$ |
| **Backtracking** | Choose $\rightarrow$ Explore $\rightarrow$ Unchoose | `BacktrackingPatterns` (Subsets LC 78, Permutations LC 46, Combination Sum LC 39), `Backtracking_Notes` | $O(2^N)$, $O(N!)$ | $O(N)$ |

### **Week 5: Binary Trees & Binary Search Trees (Phase 2 Kickoff)**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Tree DFS** | Pre/In/Post-Order + Bottom-Up Height | `BinaryTreeDFS` (Max Depth LC 104), `BinaryTree_DFS_Notes` | $O(N)$ | $O(H)$ |
| **Tree BFS** | Queue + `levelSize` Snapshot | `BinaryTreeBFS` (Level Order LC 102, Zigzag LC 103), `BinaryTreeBFSExtensions` (Right View LC 199, Avg Levels LC 637) | $O(N)$ | $O(N)$ |
| **Tree Properties** | Post-Order Sentinel & Backtracking | `BinaryTreeDFSAdvanced` (Diameter LC 543, Balanced LC 110), `BinaryTreeProblems` (Invert LC 226, Symmetric LC 101, LCA LC 236, Path Sum II LC 113) | $O(N)$ | $O(H)$ |
| **Binary Search Trees** | Range Bounds & Divide & Conquer | `BinarySearchTree` (Search LC 700, Insert LC 701, Validate LC 98), `BSTAndConstruct` (LCA BST LC 235, Construct BT LC 105), `Week5_Trees_Review` | $O(H)$ / $O(N)$ | $O(N)$ |

### **Week 6: Heaps / Priority Queues & Graph Foundations**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Top-K Heaps** | Min/Max-Heap Inversion & Comparators | `KthLargestElement` (LC 215), `TopKElements` (Top K Frequent LC 347, K Closest LC 973), `Heap_Foundations_Notes` | $O(N \log K)$ | $O(K)$ / $O(N)$ |
| **Advanced Heaps** | Multi-Way Merge & Greedy Framing | `AdvancedHeaps` (Merge k Sorted Lists LC 23 Hard, Task Scheduler LC 621), `Advanced_Heaps_Notes` | $O(N \log K)$, $O(N)$ | $O(K)$, $O(1)$ |
| **Two Heaps** | Dual-Heap Median Balancing | `MedianFinder` (Find Median from Data Stream LC 295 Hard), `Two_Heaps_Pattern_Notes` | $O(\log N)$ / $O(1)$ | $O(N)$ |
| **Graph Foundations** | Adjacency List + BFS/DFS | `GraphTraversals` (Multi-Component BFS/DFS), `Graph_Foundations_Notes` | $O(V + E)$ | $O(V)$ |
| **Cycle Detection** | Parent Tracking & `pathVisited[]` / Kahn's | `GraphCycleDetection` (Undirected BFS/DFS, Directed DFS & Kahn's BFS), `Week6_Heaps_Graphs_Review` | $O(V + E)$ | $O(V)$ |

### **Week 7: Advanced Graphs & 1D Dynamic Programming (Days 44–50)**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Topological Sort** | Kahn's BFS & 3-State DFS Stack | `CourseScheduleTopoSort` (LC 207 & 210), `Topological_Sort_Notes` | $O(V + E)$ | $O(V + E)$ |
| **2D Grid Graphs** | DFS Flood Fill & Multi-Source BFS | `GridGraphs` (Number of Islands LC 200, Rotting Oranges LC 994), `Grid_Graphs_Notes` | $O(R \cdot C)$ | $O(R \cdot C)$ |
| **Shortest Path** | Dijkstra's + Min-Heap Relaxation | `DijkstraShortestPath` (Network Delay Time LC 743), `Dijkstra_Algorithm_Notes` | $O((V+E)\log V)$ | $O(V + E)$ |
| **Union-Find (DSU)** | Path Compression + Union by Rank | `DisjointSetUnion` (Redundant Connection LC 684, LC 323), `Union_Find_DSU_Notes` | $O(E \cdot \alpha(N))$ | $O(N)$ |
| **1D DP Foundations** | Memo $\rightarrow$ Tabulation $\rightarrow$ $O(1)$ Space | `DP1DFoundations` (Climbing Stairs LC 70, House Robber LC 198), `DP_1D_Foundations_Notes` | $O(N)$ | $O(1)$ |
| **Classic 1D DP** | Unbounded Target & Patience Binary Search | `Classic1DDPPatterns` (Coin Change LC 322, LIS LC 300), `Week7_Graphs_DP_Review` | $O(A \cdot K)$, $O(N \log N)$ | $O(A)$, $O(N)$ |

### **Week 8: 2D Dynamic Programming (Days 51–53)**
| Topic | Pattern | Problems / Modules Completed | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **2D Grid DP** | DAG Row-by-Row & $O(N)$ Rolling Row | `Grid2DDP` (Unique Paths LC 62, Min Path Sum LC 64), `Grid_2D_DP_Notes` | $O(M \cdot N)$ | $O(N)$ |
| **2D String DP** | `(m+1)x(n+1)` Padding & Edit Ops | `String2DDP` (LCS LC 1143, Edit Distance LC 72), `String_2D_DP_Notes` | $O(M \cdot N)$ | $O(M \cdot N)$ / $O(N)$ |
| **0/1 Knapsack** | Backward Sum Loop (`target -> num`) | `KnapsackDP` (Partition Equal Subset Sum LC 416, Target Sum LC 494), `Knapsack_01_DP_Notes` | $O(N \cdot T)$ | $O(T)$ |

---

## 🛠️ How to Run
Compile and run any Java file using JDK 17+:
```bash
javac src/binarysearch/KokoEatingBananas.java
java src/binarysearch/KokoEatingBananas
```
