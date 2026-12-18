# Q2. Count Pairs With Equal Digit Sum and Index Gap

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` of length `n` and an integer `d`.

A pair of indices `(i, j)` is **valid** if:

- `0 <= i < j < n`
- `j - i >= d`
- The sum of digits of `nums[i]` equals the sum of digits of `nums[j]`.

Return the **number** of valid pairs.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [12,21,30,3], d = 1

 **Output:** 6

 **Explanation:** 

The digit sums of the elements in `nums` are `[3, 3, 3, 3]`.

A pair of indices `(i, j)` is valid if both elements have the same digit sum and `j - i >= 1`.

The valid pairs are:

- For `i = 0`: `(0, 1)`, `(0, 2)`, `(0, 3)`
- For `i = 1`: `(1, 2)`, `(1, 3)`
- For `i = 2`: `(2, 3)`

Therefore, the answer is 6.

 **Example 2:** 

 **Input:** nums = [13,23,5,31], d = 2

 **Output:** 1

 **Explanation:** 

The digit sums of the elements in `nums` are `[4, 5, 5, 4]`.

A pair of indices `(i, j)` is valid if both elements have the same digit sum and `j - i >= 2`.

The only valid pair is `(0, 3)`. Therefore, the answer is 1.

 **Example 3:** 

 **Input:** nums = [5], d = 1

 **Output:** 0

 **Explanation:** 

Since the array contains only one element, no pair of indices `(i, j)` can satisfy `0 <= i < j < n`.

Therefore, the answer is 0.

 

 **Constraints:** 

- `1 <= n == nums.length <= 105`
- `1 <= nums[i] <= 109`
- `1 <= d <= n`

## Solution

**Language:** Java  
**Runtime:** 84 ms (beats 28.38%)  
**Memory:** 124.6 MB (beats 20.31%)  
**Submitted:** 2026-12-18T04:24:34.056Z  

```java
class Solution {
    public long countPairs(int[] nums, int d) {
        long ans=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int j=d;j<n;j++){
            int ds1=digitSum(nums[j-d]);
            map.put(ds1,map.getOrDefault(ds1,0)+1);

            int ds2=digitSum(nums[j]);
             if(map.containsKey(ds2)){
                 ans+=map.get(ds2);
             }
        }

        return ans;
        
    }

    public int digitSum(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
    
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/)