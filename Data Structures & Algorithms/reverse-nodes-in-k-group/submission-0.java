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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy;

        while (true) {
            // find the k-th node from groupPrev; if it doesn't exist, stop
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null)
                break;

            ListNode groupNext = kth.next;

            // reverse the group; start prev at groupNext so the tail links forward
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            // reconnect: groupPrev -> old kth (new group head), and move on
            ListNode newGroupTail = groupPrev.next; // old first node, now the tail
            groupPrev.next = kth;
            groupPrev = newGroupTail;
        }

        return dummy.next;
    }
}
