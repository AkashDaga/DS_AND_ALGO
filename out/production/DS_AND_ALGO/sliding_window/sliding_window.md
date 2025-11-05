# Sliding Window Pattern in DSA

## 1. What is Sliding Window?

Sliding Window is a pattern used to optimize problems that involve **subarrays or substrings**. Instead of recalculating results for each subarray/substring, you maintain a "window" and slide it across the array/string.

* Reduces **time complexity** from O(n²) → O(n)
* Commonly used for **contiguous sequences**

---

## 2. When to Use Sliding Window

* Problems asking for **subarrays/substrings** with certain properties:

    * Max/min sum
    * Max/min length
    * Count of elements
* Problems involving **continuous sequences**

**Example problem types:**

* Maximum sum of subarray of size `k`
* Longest substring with at most `k` distinct characters
* Minimum size subarray with sum ≥ `target`

---

## 3. Types of Sliding Window

### A. Fixed-Size Window

* Window size `k` is fixed.
* Slide the window one step at a time and update the result incrementally.

**Example Problem 1:** Maximum sum of subarray of size `k`

**Example Problem 2:** Count of distinct elements in every window of size `k`

### B. Variable-Size Window (Dynamic Window)

* Window size can **expand or shrink** depending on a condition.
* Useful for problems like longest/shortest substring with constraints.

**Example Problem 1:** Minimum size subarray with sum ≥ `target`

**Example Problem 2:** Longest substring with at most `k` distinct characters

---

## 4. Steps to Solve Sliding Window Problems

1. Identify if problem involves **subarrays/substrings**
2. Determine **window type** (fixed or dynamic)
3. Initialize pointers (`left=0, right=0`) and **window data structures**
4. Expand window by moving `right` pointer
5. Shrink window from `left` if needed
6. Update result after each window adjustment

---

## 5. Common Problem Variants and Example Problems

1. **Maximum / Minimum Sum of Subarray of Size K (Fixed-size window)**

    * Problem 1: Maximum sum of subarray of size `k`
    * Problem 2: Minimum sum of subarray of size `k`

2. **Longest / Shortest Substring with Condition (Dynamic window)**

    * Problem 1: Longest substring with at most `k` distinct characters
    * Problem 2: Shortest substring containing all characters of another string

3. **Count of Subarrays with Certain Property (Fixed/Dynamic window)**

    * Problem 1: Count of subarrays with sum equal to `k`
    * Problem 2: Count of subarrays with at most `k` distinct integers

4. **Sliding Window with Character Frequency (Dynamic window)**

    * Problem 1: Longest substring with at most `k` repeating characters
    * Problem 2: Longest substring without repeating characters

---

## 6. Solve These Problems to Master Sliding Window

To truly master the Sliding Window technique, practice a variety of problems that utilize both fixed-size and dynamic sliding windows. Below is a curated list of problems categorized by their respective sliding window variants with links to LeetCode.

### 1. Fixed-Size Sliding Window

* **Maximum Sum of Subarray of Size K**
  *Problem:* Given an array of integers and a number `k`, find the maximum sum of a subarray of size `k`.
  [LeetCode 643](https://leetcode.com/problems/maximum-average-subarray-i/)
  *Solution:* [Click Here To See The Code](problems/SlidingWindowProblem1.java)

* **First Negative Integer in Every Window of Size K**
  *Problem:* Given an array and a number `k`, find the first negative integer in every window of size `k`.
  [LeetCode 2653](https://leetcode.com/problems/sliding-subarray-beauty/description/)
 *Solution:* [Click Here To See The Code](problems/SlidingWindowProblem2.java)

* **Count of Subarrays with Sum Equal to K**
  *Problem:* Given an array of integers and a number `k`, count the number of subarrays whose sum equals `k`.
  [LeetCode 325](https://leetcode.com/problems/number-of-subarrays-with-sum-equal-to-k/)

* **Average of Subarrays of Size K**
  *Problem:* Find the average of all contiguous subarrays of size `k`.
  [LeetCode 643](https://leetcode.com/problems/maximum-average-subarray-i/)

### 2. Dynamic Sliding Window

* **Longest Substring Without Repeating Characters**
  [LeetCode 3](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

* **Longest Substring with At Most K Distinct Characters**
  [LeetCode 340](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)

* **Smallest Subarray with Sum Greater than or Equal to K**
  [LeetCode 209](https://leetcode.com/problems/minimum-size-subarray-sum/)

* **Subarray Product Less Than K**
  [LeetCode 713](https://leetcode.com/problems/subarray-product-less-than-k/)

### 3. Sliding Window with Character Frequency

* **Permutation in String**
  [LeetCode 567](https://leetcode.com/problems/permutation-in-string/)

* **Find All Anagrams in a String**
  [LeetCode 438](https://leetcode.com/problems/find-all-anagrams-in-a-string/)

* **Longest Substring with At Most K Repeating Characters**
  [LeetCode 424](https://leetcode.com/problems/longest-repeating-character-replacement/)

* **Number of Substrings Containing All Three Characters**
  [LeetCode 1358](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/)

---

## 7. Tips / Common Mistakes

* Always check the **boundaries** (`left` and `right`)
* Only for **contiguous elements**
* Maintain **window information** (sum, counts, set) dynamically
* Dry run with small examples

---

## 8. Summary

* Sliding Window reduces O(n²) → O(n)
* **Fixed-size window:** easy, slide one element at a time
* **Variable-size window:** expand/shrink dynamically based on conditions
* Tools: sum, HashMap, HashSet, counters
* Patterns: max/min sum, longest/shortest substring, count subarrays
