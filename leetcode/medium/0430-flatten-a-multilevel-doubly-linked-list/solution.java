/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/


class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }
        helpingRec(head);
        return head;
    }

    // Returns [head, tail] of the flattened list starting at node
    private Node[] helpingRec(Node node) {
        Node curr = node;
        Node prev = null;

        while (curr != null) {
            if (curr.child != null) {
                Node nex = curr.next;

                // Faith: returns flattened child's {head, tail}
                Node[] ptrs = helpingRec(curr.child);
                Node childHead = ptrs[0];
                Node childTail = ptrs[1];

                // Connect curr <-> childHead
                curr.next = childHead;
                childHead.prev = curr;
                curr.child = null;

                // Connect childTail <-> nex
                if (nex != null) {
                    childTail.next = nex;
                    nex.prev = childTail;
                }

                // Jump to the tail so we don't re-traverse the child list
                prev = childTail;
                curr = nex;
            } else {
                prev = curr;
                curr = curr.next;
            }
        }

        return new Node[]{node, prev};
    }
}