/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/
class Solution {
    public Node flatten(Node head) {
        flattenList(head);
        return head;
    }

    private Node flattenList(Node head) {
        Node temp = head;
        Node tail = head;

        while (temp != null) {
            Node nextNode = temp.next;

            if (temp.child != null) {
                Node childHead = temp.child;
                Node childTail = flattenList(childHead);

                temp.next = childHead;
                childHead.prev = temp;

                childTail.next = nextNode;

                if (nextNode != null) {
                    nextNode.prev = childTail;
                }

                temp.child = null;
                tail = childTail;
            } else {
                tail = temp;
            }

            temp = nextNode;
        }

        return tail;
    }
}