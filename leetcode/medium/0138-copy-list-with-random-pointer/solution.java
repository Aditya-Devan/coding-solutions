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