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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((list1, list2) -> Integer.compare(list1.val, list2.val));
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (ListNode node : lists) {
            if (null != node) {
                pq.offer(node);
            }
        }

        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            current.next = node;
            current = current.next;
            node = node.next;
            if (node != null) {
                pq.offer(node);
            }
        }

        return dummy.next;
    }
}
