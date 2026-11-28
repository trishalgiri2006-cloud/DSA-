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
    public ListNode oddEvenList(ListNode head) {

        if (head == null || head.next == null)
            return head;

        ListNode curr = head;
        ListNode head1 = head.next;
        ListNode curr2 = head1;

        while (curr.next != null && curr2.next != null) {

            curr.next = curr.next.next;
            curr = curr.next;

            curr2.next = curr2.next.next;
            curr2 = curr2.next;
        }

        curr.next = head1;

        return head;
    }
}