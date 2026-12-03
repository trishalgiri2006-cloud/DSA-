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
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0)
            return head;

        ListNode slow = head, fast = head;
        ListNode target = null, prev = null;
        int i = 0, total, ele, it;

        while (fast.next != null && fast.next.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
            i++;
        }

        if (fast.next != null) {
            total = (2 * i) + 1;
            fast = fast.next;
        } else {
            total = 2 * i;
        }

        k = k % (total + 1);

        if (k == 0)
            return head;

        ele = total - (k - 1);

        if (ele == i) {
            target = slow;
        } else if (ele > i) {
            it = ele - i;
            target = slow;

            while (it != 0) {
                prev = target;
                target = target.next;
                it--;
            }
        } else {
            it = ele;
            target = head;

            while (it != 0) {
                prev = target;
                target = target.next;
                it--;
            }
        }

        fast.next = head;
        head = target;
        prev.next = null;

        return head;
    }
}