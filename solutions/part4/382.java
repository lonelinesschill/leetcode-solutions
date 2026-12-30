import java.util.Random;

class Solution {

    private ListNode head;
    private Random random;

    public Solution(ListNode head) {
        this.head = head;
        this.random = new Random();
    }

    public int getRandom() {
        int result = head.val;

        ListNode curr = head.next;
        int i = 2;

        while (curr != null) {
            // pick current node with probability 1/i
            if (random.nextInt(i) == 0) {
                result = curr.val;
            }

            curr = curr.next;
            i++;
        }

        return result;
    }
}