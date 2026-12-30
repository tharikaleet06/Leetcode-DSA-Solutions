# 209. Minimum Size Subarray Sum

**Difficulty:** Medium  
**Pattern:** Variable Size Sliding Window  
**LeetCode:** [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)

## Problem Statement

Given an array of positive integers `nums` and a positive integer `target`, return the minimum length of a contiguous subarray whose sum is greater than or equal to `target`.

If no such subarray exists, return `0`.

## Example

**Input:**
- target = 7
- nums = [2, 3, 1, 2, 4, 3]

**Output:** 2

**Explanation:** The subarray [4, 3] has a sum of 7 and a minimum length of 2.

## Approach — Sliding Window

- Initialize left pointer, sum and minimum length.
- Expand the window using the right pointer.
- Add the current element to the sum.
- While the sum is greater than or equal to the target:
  - Update the minimum length.
  - Remove the leftmost element.
  - Move the left pointer forward.
- Return the minimum length or 0 if no valid window exists.

## Dry Run

| Window | Sum | Minimum Length |
|--------|-----|----------------|
| [2] | 2 | ∞ |
| [2,3] | 5 | ∞ |
| [2,3,1] | 6 | ∞ |
| [2,3,1,2] | 8 | 4 |
| [3,1,2,4] | 10 | 4 |
| [1,2,4] | 7 | 3 |
| [4,3] | 7 | 2 |

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## When to Use This Pattern

- Contiguous subarray problems.
- Minimum or maximum window length.
- Variable-sized windows.
- Positive elements with a target sum.

## Key Takeaway

Expand the window until the condition is satisfied, then shrink it to find the minimum valid length.

## Revision

⭐ Important Sliding Window Problem
```
