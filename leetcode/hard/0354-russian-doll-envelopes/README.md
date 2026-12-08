# Russian Doll Envelopes

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a 2D array of integers `envelopes` where `envelopes[i] = [wi, hi]` represents the width and the height of an envelope.

One envelope can fit into another if and only if both the width and height of one envelope are greater than the other envelope's width and height.

Return  *the maximum number of envelopes you can Russian doll (i.e., put one inside the other)*.

 **Note:**  You cannot rotate an envelope.

 

Original
Java
 **Example 1:** 

```
Input: envelopes = [[5,4],[6,4],[6,7],[2,3]]
Output: 3
Explanation: The maximum number of envelopes you can Russian doll is 3 ([2,3] => [5,4] => [6,7]).

```

 **Example 2:** 

```
Input: envelopes = [[1,1],[1,1],[1,1]]
Output: 1

```

 

 **Constraints:** 

- 1 <= envelopes.length <= 105
- envelopes[i].length == 2
- 1 <= wi, hi <= 105

## Solution

**Language:** Java  
**Runtime:** 42 ms (beats 53.01%)  
**Memory:** 102.6 MB (beats 11.71%)  
**Submitted:** 2026-12-08T06:19:41.471Z  

```java
class Solution {
    public int maxEnvelopes(int[][] envelopes) {
       
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1]; 
            }
            return a[0] - b[0]; 
        });

      int[] heights = Arrays.stream(envelopes).mapToInt(e -> e[1]).toArray();
        return lengthOfLIS(heights);

    }

     public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int left = 0;
            int right = size;
            while (left < right) {
                int mid = (left + right) >> 1;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = num;      
            if (left == size) {
                size++;                                                              
            }
        }

        return size;
    }
    
}

```

---

[View on LeetCode](https://leetcode.com/problems/russian-doll-envelopes/)