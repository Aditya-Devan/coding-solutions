# Q2. Decrypt the Message

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` representing an encrypted message consisting of one or more tokens.

Each token consists of lowercase English letters, followed by `'#'` and an integer representing its encryption key. The tokens are separated by single spaces.

To **decrypt** a token, shift each letter **backward** by the number of positions specified by its key. The alphabet wraps around, so shifting `'a'` backward by one position produces `'z'`.

Return the **decrypted message**, with the keys removed and the decrypted words in their original order, separated by single spaces.

 

Original
Java
 **Example 1:** 

 **Input:** s = "abc#1"

 **Output:** "zab"

 **Explanation:** 

- The token `"abc#1"` has a key of 1, so each letter is shifted backward by one position.
- The letter `'a'` wraps around to `'z'`, while `'b'` and `'c'` become `'a'` and `'b'`, respectively.
- Thus, the decrypted message is `"zab"`.

 **Example 2:** 

 **Input:** s = "az#2 bcd#27"

 **Output:** "yx abc"

 **Explanation:** 

- The token `"az#2"` has a key of 2, so its letters are shifted backward by two positions, becoming `"yx"`.
- The token `"bcd#27"` has a key of 27, which is equivalent to shifting backward by one position. Its letters become `"abc"`.
- Thus, the decrypted message is `"yx abc"`.

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters, `'#'`, digits, and spaces.
- Tokens are separated by exactly one space, with no leading or trailing spaces.
- Each token contains one or more lowercase English letters, followed by `'#'` and an integer in the range `[1, 109]` without leading zeros.

## Solution

**Language:** Java  
**Runtime:** 120 ms (beats 41.11%)  
**Memory:** 53 MB (beats 14.55%)  
**Submitted:** 2026-12-19T05:25:11.826Z  

```java
class Solution {
    public String decryptMessage(String s) {
        String[] tokens = s.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < tokens.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(decryptToken(tokens[i]));
        }

        return result.toString();
    }

    private String decryptToken(String token) {
        int hashIdx = token.indexOf('#');
        String word = token.substring(0, hashIdx);
        int key = Integer.parseInt(token.substring(hashIdx + 1));
        int shift = key % 26;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            char shifted = (char) ('a' + (c - 'a' - shift + 26) % 26);
            sb.append(shifted);
        }

        return sb.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/decrypt-the-message/)