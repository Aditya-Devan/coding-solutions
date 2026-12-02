# Smallest String With Swaps

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs`  **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

 

Original
Java
 **Example 1:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"

```

 **Example 2:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
```

 **Example 3:** 

```
Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"

```

 

 **Constraints:** 

- 1 <= s.length <= 10^5
- 0 <= pairs.length <= 10^5
- 0 <= pairs[i][0], pairs[i][1] < s.length
- s only contains lower case English letters.

## Solution

**Language:** Java  
**Runtime:** 82 ms (beats 17.00%)  
**Memory:** 96.6 MB (beats 15.22%)  
**Submitted:** 2026-12-02T08:47:56.835Z  

```java
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        ArrayList<Integer>[] graph = new ArrayList[n];

        for(int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(List<Integer> edge : pairs) {
            int u = edge.get(0);
            int v = edge.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        StringBuilder str = new StringBuilder(s);

        // Find connected components
        for(int i = 0; i < n; i++) {

            if(visited[i]) continue;

            ArrayList<Integer> indices = new ArrayList<>();
            ArrayList<Character> chars = new ArrayList<>();

            ArrayDeque<Integer> q = new ArrayDeque<>();

            q.add(i);
            visited[i] = true;

            while(!q.isEmpty()) {

                int curr = q.remove();

                indices.add(curr);
                chars.add(s.charAt(curr));

                for(int neigh : graph[curr]) {

                    if(!visited[neigh]) {
                        visited[neigh] = true;
                        q.add(neigh);
                    }
                }
            }

            // Sort indices and characters
            Collections.sort(indices);
            Collections.sort(chars);

            // Place smallest characters at smallest indices
            for(int j = 0; j < indices.size(); j++) {
                str.setCharAt(indices.get(j), chars.get(j));
            }
        }

        return str.toString();
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/smallest-string-with-swaps/)