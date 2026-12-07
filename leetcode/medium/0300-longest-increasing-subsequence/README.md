# Longest Increasing Subsequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, return *the length of the longest  **strictly increasing**   subsequence***.

 

Original
Java
 **Example 1:** 

```
Input: nums = [10,9,2,5,3,7,101,18]
Output: 4
Explanation: The longest increasing subsequence is [2,3,7,101], therefore the length is 4.

```

 **Example 2:** 

```
Input: nums = [0,1,0,3,2,3]
Output: 4

```

 **Example 3:** 

```
Input: nums = [7,7,7,7,7,7,7]
Output: 1

```

 

 **Constraints:** 

- 1 <= nums.length <= 2500
- -104 <= nums[i] <= 104

 

 **Follow up:**  Can you come up with an algorithm that runs in `O(n log(n))` time complexity?

## Solution

**Language:** Java  
**Runtime:** 43 ms (beats 47.17%)  
**Memory:** 45.5 MB (beats 73.38%)  
**Submitted:** 2026-12-07T05:21:29.796Z  

```java
class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int res[]=new int[n];
        int ans=1;
        for(int i=0;i<n;i++){
            res[i]=1;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    res[i]=Math.max(res[i],res[j]+1);
                    ans=Math.max(ans,res[i]);
                }
            }
        }

        return ans;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-increasing-subsequence/)