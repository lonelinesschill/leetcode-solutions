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
    public ListNode swapPairs(ListNode head) {
        // Создаем фиктивный узел перед головой списка
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // Проверяем, что впереди есть хотя бы два узла для обмена
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Перенаправляем ссылки
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Сдвигаем prev на конец текущей перевернутой пары
            prev = first;
        }

        return dummy.next;
    }
}
