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
**Runtime:** 247 ms (beats 11.83%)  
**Memory:** 93.8 MB (beats 9.21%)  
**Submitted:** 2026-12-02T14:35:09.040Z  

```java
import java.util.*;

class Solution {
    private static class FenwickTree {
        private final int[] bit;

        FenwickTree(int size) {
            this.bit = new int[size + 1];
        }

        void add(int idx, int delta) {
            for (int i = idx; i < bit.length; i += i & -i) {
                bit[i] += delta;
            }
        }

        int query(int idx) {
            int sum = 0;
            for (int i = idx; i > 0; i -= i & -i) {
                sum += bit[i];
            }
            return sum;
        }
    }

    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long lo = lower;
        long hi = upper;

        // Collect all values that will be queried or inserted
        long[] candidates = new long[(n + 1) * 3];
        int ptr = 0;
        for (long p : prefix) {
            candidates[ptr++] = p;
            candidates[ptr++] = p - lo;
            candidates[ptr++] = p - hi;
        }

        Arrays.sort(candidates);
        int m = 0;
        for (int i = 0; i < candidates.length; i++) {
            if (i == 0 || candidates[i] != candidates[i - 1]) {
                candidates[m++] = candidates[i];
            }
        }
        long[] uniqueVals = Arrays.copyOf(candidates, m);

        FenwickTree ft = new FenwickTree(m);
        int count = 0;

        for (long p : prefix) {
            // Number of prior prefix sums <= p - lo
            int rightRank = lowerBound(uniqueVals, p - lo) + 1;
            // Number of prior prefix sums < p - hi
            int leftRank = lowerBound(uniqueVals, p - hi) + 1;

            count += ft.query(rightRank) - ft.query(leftRank - 1);

            int curRank = lowerBound(uniqueVals, p) + 1;
            ft.add(curRank, 1);
        }

        return count;
    }

    // First index in sorted arr where arr[idx] >= target
    private int lowerBound(long[] arr, long target) {
        int left = 0;
        int right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-of-range-sum/)