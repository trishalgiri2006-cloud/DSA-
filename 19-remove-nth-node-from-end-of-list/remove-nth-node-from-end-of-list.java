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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode start = head;
        ListNode prev = null;
        int i = 1;
        while (slow.next != null && fast.next != null
                && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            i++;
        }
        int total = 0;
        if (fast.next == null) {
            total = (i * 2) - 1;
        } else {
            total = i * 2;
        }
        total = total + 1;
        int ele = total - n;
        if (ele == 1) {
            return head.next;
        }
        if (ele > i) {
            int it = ele - i;
            while (it != 0) {
                prev = slow;
                slow = slow.next;
                it--;
            }
        } else {
            int it = ele - 1;

            while (it != 0) {
                prev = start;
                start = start.next;
                it--;
            }
        }
        prev.next = prev.next.next;
        return head;
    }
}
