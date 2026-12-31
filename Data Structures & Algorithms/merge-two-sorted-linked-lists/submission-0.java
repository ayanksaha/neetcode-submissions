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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null) {
            return null;
        }

        ListNode res = null;
        ListNode temp = null;
        ListNode ptr = null;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                temp = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                temp = new ListNode(list2.val);
                list2 = list2.next;
            }

            if (res == null) {
                res = temp;
                ptr = temp;
            } else {
                ptr.next = temp;
                ptr = ptr.next;
            }
        }
        if (list1 != null) {
            if (res == null) {
                res = list1;
                ptr = list1;
            } else {
                ptr.next = list1;
            }
        }
        if (list2 != null) {
            if (res == null) {
                res = list2;
                ptr = list2;
            } else {
                ptr.next = list2;
            }
        }
        return res;
    }
}