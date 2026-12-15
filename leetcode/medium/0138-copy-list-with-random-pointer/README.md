# Copy List with Random Pointer

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A linked list of length `n` is given such that each node contains an additional random pointer, which could point to any node in the list, or `null`.

Construct a  **deep copy**  of the list. The deep copy should consist of exactly `n`  **brand new**  nodes, where each new node has its value set to the value of its corresponding original node. Both the `next` and `random` pointer of the new nodes should point to new nodes in the copied list such that the pointers in the original list and copied list represent the same list state.  **None of the pointers in the new list should point to nodes in the original list**.

For example, if there are two nodes `X` and `Y` in the original list, where `X.random --> Y`, then for the corresponding two nodes `x` and `y` in the copied list, `x.random --> y`.

Return  *the head of the copied linked list*.

The linked list is represented in the input/output as a list of `n` nodes. Each node is represented as a pair of `[val, random_index]` where:

- val: an integer representing Node.val
- random_index: the index of the node (range from 0 to n-1) that the random pointer points to, or null if it does not point to any node.

Your code will  **only**  be given the `head` of the original linked list.

 

 **Example 1:** 

```
Input: head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]

```

 **Example 2:** 

```
Input: head = [[1,1],[2,1]]
Output: [[1,1],[2,1]]

```

 **Example 3:** 

```
Input: head = [[3,null],[3,0],[3,null]]
Output: [[3,null],[3,0],[3,null]]

```

 

 **Constraints:** 

- 0 <= n <= 1000
- -104 <= Node.val <= 104
- Node.random is null or is pointing to some node in the linked list.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 5.55%)  
**Memory:** 46.3 MB (beats 15.03%)  
**Submitted:** 2026-12-15T05:40:53.560Z  

```java
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        Map<Node, Integer> oldToIndex = new HashMap<>();
        Map<Integer, Node> indexToNew = new HashMap<>();

        // Pass 1: Clone nodes and store index mappings in both maps
        Node curr = head;
        int index = 0;
        while (curr != null) {
            oldToIndex.put(curr, index);
            indexToNew.put(index, new Node(curr.val));
            curr = curr.next;
            index++;
        }

        // Pass 2: Connect next and random pointers using the maps
        curr = head;
        index = 0;
        while (curr != null) {
            Node copyNode = indexToNew.get(index);

            if (curr.next != null) {
                copyNode.next = indexToNew.get(index + 1);
            }
            if (curr.random != null) {
                int randomIndex = oldToIndex.get(curr.random);
                copyNode.random = indexToNew.get(randomIndex);
            }

            curr = curr.next;
            index++;
        }

        return indexToNew.get(0);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/copy-list-with-random-pointer/)