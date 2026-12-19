# Valid Prefix Sum Rearrangement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `k`.

A **rearrangement** of `nums` is called **valid** if no **prefix** sum is **equal** to `k`.

Return **any** valid rearrangement of `nums`. If no valid rearrangement exists, return an **empty** array.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [3,1,4,2], k = 5

 **Output:** [1,2,3,4]

 **Explanation:** 

- One of the valid rearrangements of `nums` is `[1, 2, 3, 4]`.
- The prefix sums for this arrangement are 1, 3, 6, and 10, none of which are equal to `k = 5`.

 **Example 2:** 

 **Input:** nums = [1,2,3], k = 6

 **Output:** []

 **Explanation:** 

- The sum of all elements of `nums` is 6, so the prefix sum of the entire array is always 6 regardless of the rearrangement.
- Therefore, no valid rearrangement exists, so the answer is an empty array.

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `1 <= nums[i] <= 109`
- `1 <= k <= 1014`

## Solution

**Language:** Java  
**Runtime:** 61 ms (beats 37.06%)  
**Memory:** 153.7 MB (beats 80.14%)  
**Submitted:** 2026-12-19T06:20:00.144Z  

```java
class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);

        long totalSum = 0;
        int badIndex = -1;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            if (totalSum == k) {
                badIndex = i;
            }
        }

        if (totalSum == k) {
            return new int[0];
        }

        if (badIndex == -1) {
            return nums;
        }

        if (nums[badIndex] != nums[n - 1]) {
            swap(nums, badIndex, n - 1);
            return nums;
        }

        if (nums[0] < nums[n - 1]) {
            swap(nums, 0, n - 1);
            return nums;
        }

        return new int[0];
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}


```

---

[View on LeetCode](https://leetcode.com/problems/valid-prefix-sum-rearrangement/)