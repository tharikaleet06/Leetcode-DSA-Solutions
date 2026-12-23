# 2461. Maximum Sum of Distinct Subarrays With Length K

[LeetCode Problem](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)

## Pattern
**Sliding Window → Fixed Size → HashMap → Maximum Sum**

## Problem
Given an integer array `nums` and an integer `k`, return the maximum sum of a subarray of length `k` containing all distinct elements.

If no such subarray exists, return `0`.

## Approach

Use a **Fixed-Size Sliding Window with a HashMap** to maintain the frequency of elements and the sum of distinct elements.

### 1. Initialize the First Window
- Traverse the first `k` elements.
- Store the frequency of each element in the HashMap.
- Add an element to `sum` only when its frequency becomes `1`.

### 2. Check the Validity of the Window
- If `map.size() == k`, all elements are distinct.
- Update `max` with the current sum.

### 3. Slide the Window

**Incoming element:**
- Increase its frequency.
- If its frequency becomes `1`, add it to `sum`.

**Outgoing element:**
- If its frequency is `1`, subtract it from `sum`.
- Decrease its frequency.
- Remove it from the HashMap if its frequency becomes `0`.

### 4. Update the Maximum
- If `map.size() == k`, update the maximum sum.

## Example

```text
nums = [1, 5, 4, 2, 9, 9, 9]
k = 3
```

| Window | Distinct Sum | Valid | Max |
|--------|-------------:|:-----:|----:|
| [1, 5, 4] | 10 | Yes | 10 |
| [5, 4, 2] | 11 | Yes | 11 |
| [4, 2, 9] | 15 | Yes | 15 |
| [2, 9, 9] | 11 | No | 15 |
| [9, 9, 9] | 9 | No | 15 |

**Output:** `15`

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(k)

## When to Use This Pattern
- Fixed-length subarray.
- All elements must be distinct.
- Maximum sum of a valid window.
- Frequency-based duplicate tracking.

## Key Takeaway

Since the window contains exactly `k` elements, if `map.size() == k`, every element is unique.

Use a HashMap to maintain distinct elements efficiently without recalculating the sum for every window.

**Note:** Use `long` for `sum` and `max` to prevent integer overflow.
