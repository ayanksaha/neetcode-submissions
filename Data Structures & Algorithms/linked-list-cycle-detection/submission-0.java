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
    public boolean hasCycle(ListNode head) {
        ListNode hare = head;
        ListNode tortoise = head;

        while (Objects.nonNull(hare) && Objects.nonNull(hare.next)) {
            hare = hare.next.next;
            tortoise = tortoise.next;
            if (hare == tortoise) return true;
        }

        return false;
    }
}
