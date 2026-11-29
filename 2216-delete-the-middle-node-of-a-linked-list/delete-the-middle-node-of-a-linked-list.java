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
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode slow = head, fast = head;
        ListNode prev = null;
        while (slow.next != null && fast.next != null
                && fast.next.next != null) {

            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next != null) {
            prev = slow;
            slow = slow.next;
        }
        prev.next = slow.next;
        return head;
    }
}