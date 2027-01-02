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
    public void reorderList(ListNode head) {
        ListNode tortoise = head;
        ListNode hare = head.next;

        while (Objects.nonNull(hare) && Objects.nonNull(hare.next)) {
            tortoise = tortoise.next;
            hare = hare.next.next;
        }

        ListNode curr = tortoise.next;
        ListNode prev = null;
        tortoise.next = null;
        while (Objects.nonNull(curr)) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode ptr1 = head;
        ListNode ptr2 = prev;
        while (Objects.nonNull(ptr2)) {
            ListNode next1 = ptr1.next;
            ListNode next2 = ptr2.next;
            ptr1.next = ptr2;
            ptr2.next = next1;
            ptr1 = next1;
            ptr2 = next2;
        }
    }
}
