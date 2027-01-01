class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }

        Node curr = head;
        while (curr != null) {
            if (curr.child != null) {
                Node nextNode = curr.next;
                Node childTail = curr.child;

                while (childTail.next != null) {
                    childTail = childTail.next;
                }

                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child = null;

                childTail.next = nextNode;
                if (nextNode != null) {
                    nextNode.prev = childTail;
                }
            }
            curr = curr.next;
        }

        return head;
    }
}
