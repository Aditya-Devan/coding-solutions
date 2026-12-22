/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode chainStart = dummy;
        for (int i = 1; i < left; i++) {
            chainStart = chainStart.next;
        }

        ListNode start = chainStart.next; 
        ListNode curr = start;
        ListNode prev = null;

        for (int i = left; i <= right; i++) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }


        chainStart.next = prev; 
        start.next = curr;     

        return dummy.next;
    }
}