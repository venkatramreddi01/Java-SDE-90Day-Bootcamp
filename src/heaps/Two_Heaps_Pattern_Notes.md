# Day 40 — The Two-Heaps Pattern: Streaming Median

## 📌 Problem: Find Median from Data Stream (LC 295 - Hard)

### 1. Intuition: Why Heaps?
- A median splits a collection into two halves: **Lower Half** and **Upper Half**.
- For an odd count: Median is the maximum of the lower half.
- For an even count: Median is the average of the maximum of the lower half and the minimum of the upper half.
- Maintaining a full sorted array takes $O(N)$ insertion time.
- **Two Heaps** reduce insertion to **$O(\log N)$** and median lookup to **$O(1)$**!

---

## ⚖️ Heap Roles & Invariants

```
Lower Half (<= median)           Upper Half (>= median)
   MAX-HEAP                         MIN-HEAP
Root: max of lower half          Root: min of upper half
```

### Invariant 1: Order Invariant
$$\forall x \in \text{maxHeap}, \forall y \in \text{minHeap} \implies x \le y$$

### Invariant 2: Size Invariant
$$\text{maxHeap.size()} = \text{minHeap.size()} \quad \text{OR} \quad \text{maxHeap.size()} = \text{minHeap.size()} + 1$$

---

## ⚡ The 3-Step Balancing Blueprint

```java
public void addNum(int num) {
    maxHeap.offer(num);
    minHeap.offer(maxHeap.poll()); // order invariant
    if (maxHeap.size() < minHeap.size()) {
        maxHeap.offer(minHeap.poll()); // size invariant
    }
}
```

---

## 📊 Complexity Comparison

| Approach | Insertion (`addNum`) | Median Query (`findMedian`) | Space |
| :--- | :--- | :--- | :--- |
| **Sort every query** | $O(1)$ | $O(N \log N)$ | $O(N)$ |
| **Insertion Sort / ArrayList** | $O(N)$ (shifts) | $O(1)$ | $O(N)$ |
| **Two Heaps (Optimal)** | **$O(\log N)$** | **$O(1)$** | **$O(N)$** |

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
