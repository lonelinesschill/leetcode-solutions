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
            // Находим k-й узел от groupPrev
            ListNode kth = getKth(groupPrev, k);
            if (kth == null) {
                break; // Узлов меньше k, завершаем работу
            }
            ListNode groupNext = kth.next;

            // Разворачиваем текущую группу
            ListNode prev = kth.next;
            ListNode curr = groupPrev.next;

            while (curr != groupNext) {
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }

            // Присоединяем развернутую группу к основной части списка
            ListNode tmp = groupPrev.next; // Бывшее начало группы стало ее концом
            groupPrev.next = kth;          // Новый старт группы
            groupPrev = tmp;               // Сдвигаем groupPrev для следующей группы
        }

        return dummy.next;
    }

    // Вспомогательный метод для поиска k-го узла
    private ListNode getKth(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }
}
