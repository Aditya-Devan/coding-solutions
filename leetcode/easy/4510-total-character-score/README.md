# Q1. Total Character Score

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given two strings `word` and `chars`, and an integer array `limits` of the same length as `chars`.

For each index `i`, the first `limits[i]` **occurrences** of `chars[i]` in `word` each earn 1 point.

Any further occurrences of `chars[i]` earn 0 points. Characters of `word` that are not in `chars` also earn 0 points.

Return the **total score** of `word`, which is the sum of the points earned by all its characters.

 

Original
Java
 **Example 1:** 

 **Input:** word = "aabbc", chars = "abc", limits = [2,1,3]

 **Output:** 4

 **Explanation:** 

- Both occurrences of `'a'` earn 1 point each.
- The first occurrence of `'b'` earns 1 point, and the second earns 0 points.
- The only occurrence of `'c'` earns 1 point.

Therefore, the total score is `2 + 1 + 1 = 4`.

 **Example 2:** 

 **Input:** word = "aba", chars = "abc", limits = [1,2,5]

 **Output:** 2

 **Explanation:** 

- The first occurrence of `'a'` earns 1 point, and the second earns 0 points.
- The only occurrence of `'b'` earns 1 point.
- `'c'` does not appear in `word`, so it earns 0 points.

Therefore, the total score is `1 + 1 + 0 = 2`.

 **Example 3:** 

 **Input:** word = "leetcode", chars = "etc", limits = [2,1,2]

 **Output:** 4

 **Explanation:** 

- The first 2 occurrences of `'e'` earn 1 point each, and the third earns 0 points.
- The only occurrence of `'t'` earns 1 point.
- The only occurrence of `'c'` earns 1 point.
- The remaining characters (`'l'`, `'o'`, `'d'`) are not in `chars`, so they earn 0 points.

Therefore, the total score is `2 + 1 + 1 = 4`.

 

 **Constraints:** 

- `1 <= word.length <= 100`
- `1 <= chars.length == limits.length <= 26`
- `1 <= limits[i] <= 100`
- `word` and `chars` consist of lowercase English letters.
- All characters in `chars` are unique.

## Solution

**Language:** Java  
**Runtime:** 4 ms  
**Memory:** 46 MB (beats 100.00%)  
**Submitted:** 2026-12-21T04:40:13.422Z  

```java
class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:word.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int n=limits.length;
        int score=0;
        for(int i=0;i<n;i++){
            int occNum=limits[i];
            char ch=chars.charAt(i);
            if(map.containsKey(ch)){
                score+=Math.min(occNum,map.get(ch));
            }
        }

        return score;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/total-character-score/)