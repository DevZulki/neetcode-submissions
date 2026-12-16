class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null)
            return;

        // 1. find the middle (slow ends at the end of the first half)
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        
        
        ListNode prev = null;
        ListNode curr = slow.next;
        slow.next = null; // split the list in two
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // 3. merge the two halves alternately
        ListNode first = head;
        ListNode second = prev;
        while (second != null) {
            ListNode t1 = first.next;
            ListNode t2 = second.next;
            first.next = second;
            second.next = t1;
            first = t1;
            second = t2;
        
    }
}
}
