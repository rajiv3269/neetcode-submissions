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
    public ListNode swapPairs(ListNode head) {
        if (head == null)
            return head;
        ListNode current = head;
        ListNode dummy = new ListNode(0,head);
        ListNode prev = dummy;

        while (current != null && current.next != null) {
            ListNode secondPair = current.next.next;
            ListNode second = current.next;
            second.next = current;
            current.next = secondPair;
            prev.next = second;

            prev = current;
            current = secondPair;
        }
        return dummy.next;
    }
}
