package heaps;

import java.util.*;

/**
 * ============================================================
 *  DAY 40 — The Two-Heaps Pattern
 * ============================================================
 *
 *  PROBLEM: LeetCode 295 — Find Median from Data Stream (Hard)
 *
 *  CORE ARCHITECTURE:
 *   - Lower Half (smaller numbers) --> MAX-Heap (root is largest of lower half).
 *   - Upper Half (larger numbers)  --> MIN-Heap (root is smallest of upper half).
 *
 *  INVARIANTS:
 *   1. Order Invariant: Every element in maxHeap <= every element in minHeap.
 *   2. Size Invariant : maxHeap.size() == minHeap.size()
 *                       OR maxHeap.size() == minHeap.size() + 1.
 *
 *  TIME COMPLEXITY :
 *   - addNum(val) : O(log N) — heap insertion & balancing.
 *   - findMedian(): O(1) — direct root access.
 *  SPACE COMPLEXITY: O(N) — stores all stream elements across two heaps.
 * ============================================================
 */
public class MedianFinder {

    private PriorityQueue<Integer> maxHeap; // Lower half
    private PriorityQueue<Integer> minHeap; // Upper half

    public MedianFinder() {
        // Lower half: Max-Heap (Collections.reverseOrder)
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        // Upper half: Min-Heap (default ascending order)
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // Step 1: Add to maxHeap
        maxHeap.offer(num);

        // Step 2: Enforce order invariant (largest of maxHeap passes to minHeap)
        minHeap.offer(maxHeap.poll());

        // Step 3: Enforce size invariant (maxHeap must hold >= minHeap size)
        if (maxHeap.size() < minHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        // If odd number of elements, maxHeap root is the exact median
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        // If even number of elements, average of both roots (use 2.0 to avoid int truncation!)
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }

    // --------------------------------------------------------
    //  MAIN — Verification
    // --------------------------------------------------------
    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();

        System.out.println("=== Testing LC 295: MedianFinder ===");
        mf.addNum(1);
        System.out.println("Added 1 -> Median (Expect 1.0): " + mf.findMedian());

        mf.addNum(2);
        System.out.println("Added 2 -> Median (Expect 1.5): " + mf.findMedian());

        mf.addNum(3);
        System.out.println("Added 3 -> Median (Expect 2.0): " + mf.findMedian());

        mf.addNum(8);
        System.out.println("Added 8 -> Median (Expect 2.5): " + mf.findMedian());

        mf.addNum(5);
        System.out.println("Added 5 -> Median (Expect 3.0): " + mf.findMedian());
    }
}
