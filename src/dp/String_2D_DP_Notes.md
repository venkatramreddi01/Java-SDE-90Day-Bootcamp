# Day 52 — 2D String Dynamic Programming: LCS & Edit Distance

## 📌 1. The `(m + 1) x (n + 1)` Padding Rule
When solving DP over two strings `s1` (length $m$) and `s2` (length $n$):
- Always allocate `new int[m + 1][n + 1]`.
- Row `0` and Col `0` represent the **empty string `""`**.
- Cell `dp[i][j]` solves prefixes `s1[0..i-1]` and `s2[0..j-1]`, so always compare **`s1.charAt(i - 1)`** and **`s2.charAt(j - 1)`**.

---

## 🔗 2. Longest Common Subsequence (LC 1143)
- **Base Cases**: `dp[0][j] = 0`, `dp[i][0] = 0`.
- **Match (`s1[i-1] == s2[j-1]`)**:
  $$\text{dp}[i][j] = 1 + \text{dp}[i - 1][j - 1] \quad (\text{Diagonal} + 1)$$
- **Mismatch**:
  $$\text{dp}[i][j] = \max(\text{dp}[i - 1][j], \; \text{dp}[i][j - 1]) \quad (\max(\text{Above}, \text{Left}))$$

---

## ✍️ 3. Edit Distance (LC 72 — Levenshtein)
- **Base Cases**:
  - `dp[i][0] = i` ($i$ deletions to turn `word1[0..i-1]` into `""`)
  - `dp[0][j] = j` ($j$ insertions to turn `""` into `word2[0..j-1]`)
- **Match (`word1[i-1] == word2[j-1]`)**:
  $$\text{dp}[i][j] = \text{dp}[i - 1][j - 1] \quad (\text{0 cost!})$$
- **Mismatch**:
  - **Insert** $\rightarrow$ `dp[i][j - 1]` (**Left**)
  - **Delete** $\rightarrow$ `dp[i - 1][j]` (**Above**)
  - **Replace** $\rightarrow$ `dp[i - 1][j - 1]` (**Diagonal**)
  $$\text{dp}[i][j] = 1 + \min(\text{Insert}, \text{Delete}, \text{Replace})$$

---

## 📊 Complexity
- **Time**: $O(M \times N)$
- **Space**: $O(M \times N)$ (compressible to $O(N)$ using `prevDiag` variable)

---
*Created as part of the 90-Day SDE Master Preparation Bootcamp.*
