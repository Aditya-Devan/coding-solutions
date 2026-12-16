# Longest Non-Decreasing Subarray After Replacing at Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You are allowed to replace **at most** one element in the array with any other integer value of your choice.

Return the length of the **longest non-decreasing subarray** that can be obtained after performing at most one replacement.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous one (if it exists).

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1,2]

 **Output:** 4

 **Explanation:** 

Replacing `nums[3] = 1` with 3 gives the array [1, 2, 3, 3, 2].

The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.

 **Example 2:** 

 **Input:** nums = [2,2,2,2,2]

 **Output:** 5

 **Explanation:** 

All elements in `nums` are equal, so it is already non-decreasing and the entire `nums` forms a subarray of length 5.

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`​​​​​​​

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 100.00%)  
**Memory:** 123.6 MB (beats 7.32%)  
**Submitted:** 2026-12-16T06:28:39.266Z  

```java
class Solution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1,
            pre = 0;
        int l = 0;
        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }
            int length = r - l + 1;
            ans = Math.max(ans, Math.min(n, length + 1));
            if (
                l > 0 &&
                (pre == 1 ||
                    length == 1 ||
                    nums[l - 2] <= nums[l] ||
                    nums[l - 1] <= nums[l + 1])
            ) {
                ans = Math.max(ans, pre + length);
            }
            pre = length;
            l = r + 1;
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)