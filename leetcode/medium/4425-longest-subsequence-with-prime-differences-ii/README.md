# Q3. Longest Subsequence With Prime Differences II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

A **subsequence** of `nums` is called **good** if the **absolute** difference between every pair of **adjacent** elements in the subsequence is a **prime number**.

In other words, if a subsequence is `[nums[i1], nums[i2],..., nums[ik]]`, where `i1 < i2 <... < ik`, then `abs(nums[ij] - nums[ij-1])` must be prime for every `2 <= j <= k`.

A subsequence consisting of a single element is always considered good.

Return the length of the **longest good subsequence** of `nums`.

 **Note:** Here, `abs(x - y)` represents the absolute difference between `x` and `y`.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,4,6,10]

 **Output:** 3

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[1, 4, 6]`.
- The absolute differences between adjacent elements are `abs(4 - 1) = 3` and `abs(6 - 4) = 2`. Both 3 and 2 are prime numbers.
- Thus, the answer is 3.

 **Example 2:** 

 **Input:** nums = [1,4,10,9,6]

 **Output:** 4

 **Explanation:** 

- One of the longest good subsequences of `nums` is `[1, 4, 9, 6]`.
- The absolute differences between adjacent elements are `abs(4 - 1) = 3`, `abs(9 - 4) = 5` and `abs(6 - 9) = 3`. All of them are prime numbers.
- Thus, the answer is 4.

 

 **Constraints:** 

- `2 <= nums.length <= 1000`
- `1 <= nums[i] <= 107`

## Solution

**Language:** Java  
**Runtime:** 265 ms (beats 56.62%)  
**Memory:** 134.7 MB (beats 13.78%)  
**Submitted:** 2026-12-18T07:18:35.217Z  

```java
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int minVal = nums[0], maxVal = nums[0];
        for (int num : nums) {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
        }
        int maxDiff = maxVal - minVal;

        // Sieve of Eratosthenes: false = prime, true = composite
        boolean[] isComposite = new boolean[maxDiff + 1];
        if (maxDiff >= 0) isComposite[0] = true;
        if (maxDiff >= 1) isComposite[1] = true;
        for (int i = 2; i * i <= maxDiff; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= maxDiff; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int ans = 1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int diff = Math.abs(nums[i] - nums[j]);
                if (!isComposite[diff]) {
                    dp[j] = Math.max(dp[j], dp[i] + 1);
                    ans = Math.max(ans, dp[j]);
                }
            }
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/)