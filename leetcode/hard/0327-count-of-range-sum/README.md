# Count of Range Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer array `nums` and two integers `lower` and `upper`, return  *the number of range sums that lie in*  `[lower, upper]`  *inclusive*.

Range sum `S(i, j)` is defined as the sum of the elements in `nums` between indices `i` and `j` inclusive, where `i <= j`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-2,5,-1], lower = -2, upper = 2
Output: 3
Explanation: The three ranges are: [0,0], [2,2], and [0,2] and their respective sums are: -2, -1, 2.

```

 **Example 2:** 

```
Input: nums = [0], lower = 0, upper = 0
Output: 1

```

 

 **Constraints:** 

- 1 <= nums.length <= 105
- -231 <= nums[i] <= 231 - 1
- -105 <= lower <= upper <= 105
- The answer is guaranteed to fit in a 32-bit integer.

## Solution

**Language:** Java  
**Runtime:** 55 ms (beats 89.08%)  
**Memory:** 77.6 MB (beats 89.65%)  
**Submitted:** 2026-12-02T16:16:28.815Z  

```java
class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long[] temp = new long[n + 1];
        return (int) countAndMerge(prefix, temp, 0, n + 1, (long) lower, (long) upper);
    }

    // Operates on half-open interval [start, end)
    private long countAndMerge(long[] prefix, long[] temp, int start, int end, long lower, long upper) {
        if (end - start <= 1) {
            return 0L;
        }

        int mid = start + (end - start) / 2;
        long count = countAndMerge(prefix, temp, start, mid, lower, upper)
                   + countAndMerge(prefix, temp, mid, end, lower, upper);

        // Count pairs (leftIdx, rightIdx) with leftIdx in [start, mid) and rightIdx in [mid, end)
        // such that lower <= prefix[rightIdx] - prefix[leftIdx] <= upper
        int lowBound = mid;
        int highBound = mid;
        for (int leftIdx = start; leftIdx < mid; leftIdx++) {
            while (lowBound < end && prefix[lowBound] - prefix[leftIdx] < lower) {
                lowBound++;
            }
            while (highBound < end && prefix[highBound] - prefix[leftIdx] <= upper) {
                highBound++;
            }
            count += (highBound - lowBound);
        }

        // Standard merge of two sorted halves [start, mid) and [mid, end)
        int i = start;
        int j = mid;
        int k = start;
        while (i < mid && j < end) {
            if (prefix[i] <= prefix[j]) {
                temp[k++] = prefix[i++];
            } else {
                temp[k++] = prefix[j++];
            }
        }
        while (i < mid) {
            temp[k++] = prefix[i++];
        }
        while (j < end) {
            temp[k++] = prefix[j++];
        }
        for (int idx = start; idx < end; idx++) {
            prefix[idx] = temp[idx];
        }

        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-of-range-sum/)