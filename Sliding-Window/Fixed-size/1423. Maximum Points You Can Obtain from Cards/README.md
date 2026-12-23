# 1423. Maximum Points You Can Obtain from Cards

[LeetCode Problem](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/)

## Pattern
**Sliding Window → Fixed Size → Prefix + Suffix → Maximum Sum**

## Problem
Given an integer array `cardPoints` and an integer `k`, return the maximum score obtainable by selecting exactly `k` cards.

You can only pick cards from either the beginning or the end of the array.

## Approach

Use a **Fixed-Size Sliding Window** by initially selecting the first `k` cards and gradually replacing cards from the beginning with cards from the end.

### 1. Initialize the First Selection
- Calculate the sum of the first `k` elements.
- Initialize `max` with this sum.
- Initially, all selected cards are from the left side.

### 2. Replace Left Cards with Right Cards
- Traverse the selected cards from index `k-1` to `0`.
- Add one card from the right side.
- Remove one previously selected card from the left side.
- Maintain exactly `k` selected cards.

### 3. Update the Maximum
- After every replacement, calculate the maximum score.
- Consider every possible combination of left and right selections.

### 4. Return the Result
- Return the maximum score obtained across all possible combinations.

## Example

```text
cardPoints = [1, 2, 3, 4, 5, 6, 1]
k = 3
```

| Left Selection | Right Selection | Sum | Max |
|----------------|-----------------|----:|----:|
| [1, 2, 3] | [] | 6 | 6 |
| [1, 2] | [1] | 4 | 6 |
| [1] | [6, 1] | 8 | 8 |
| [] | [5, 6, 1] | 12 | 12 |

**Output:** `12`

## Complexity Analysis
- **Time Complexity:** O(k)
- **Space Complexity:** O(1)

## When to Use This Pattern
- Selecting exactly `k` elements.
- Picking elements only from either end.
- Maximizing the total score.
- Exploring combinations of prefix and suffix elements.
- Replacing elements incrementally without recalculating the entire sum.

## Key Takeaway

Instead of exploring every possible sequence of left and right picks, consider only the `k + 1` possible combinations.

```text
k Left     + 0 Right
k-1 Left   + 1 Right
k-2 Left   + 2 Right
...
0 Left     + k Right
```

Maintain a running sum by adding one right-side card and removing one left-side card.

This reduces the time complexity to O(k).
```
