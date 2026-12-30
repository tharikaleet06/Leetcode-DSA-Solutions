# 3. Longest Substring Without Repeating Characters

**Difficulty:** Medium  
**Pattern:** Variable Size Sliding Window + HashSet  
**LeetCode:** [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

## Problem Statement

Given a string `s`, find the length of the longest substring without repeating characters.

## Example

**Input:** `s = "abcabcbb"`

**Output:** `3`

**Explanation:** The longest substring without repeating characters is `"abc"`, whose length is 3.

## Approach — Sliding Window + HashSet

- Initialize a HashSet to store unique characters.
- Initialize `l = 0` and `max = 0`.
- Expand the window using the right pointer.
- If the current character already exists in the HashSet:
  - Remove the leftmost character from the HashSet.
  - Move the left pointer forward.
  - Repeat until the duplicate is removed.
- Add the current character to the HashSet.
- Update the maximum window length.
- Return `max`.

## Dry Run

**Input:** `s = "abcabcbb"`

| r | Character | Window | Max Length |
|---|-----------|--------|------------|
| 0 | a | a | 1 |
| 1 | b | ab | 2 |
| 2 | c | abc | 3 |
| 3 | a | bca | 3 |
| 4 | b | cab | 3 |
| 5 | c | abc | 3 |
| 6 | b | cb | 3 |
| 7 | b | b | 3 |

**Output:** `3`

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(min(n, k))

Where `k` is the size of the character set.

## When to Use This Pattern

- Longest substring without duplicates.
- Finding unique characters in a contiguous window.
- Variable-sized sliding window.
- Maintaining character uniqueness using HashSet.

## Key Takeaway

Expand the window and shrink whenever a duplicate character appears.

## Revision

⭐ Important Sliding Window Problem
