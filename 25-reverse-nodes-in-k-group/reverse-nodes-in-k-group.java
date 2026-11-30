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
        ListNode curr = head, temp = head;
        ListNode temp1 = null, temp2 = null;
        while (curr != null) {
            int count = k - 1;
            temp = curr;
            while (count != 0 && temp.next != null) {
                temp = temp.next;
                count--;
            }
            if (count != 0)
                break;
            temp1 = temp.next;
            if (temp2 != null)
                temp2.next = temp;
            else
                head = temp;
            temp2 = curr;
            count = k;
            while (count != 0 && curr != null) {
                ListNode next = curr.next;
                curr.next = temp1;
                temp1 = curr;
                curr = next;
                count--;
            }
        }
        return head;
    }
}