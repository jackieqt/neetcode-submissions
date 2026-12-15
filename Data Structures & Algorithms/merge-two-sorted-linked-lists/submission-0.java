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
        
        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        ListNode curr3;
        ListNode curr1 = list1;
        ListNode curr2 = list2;
        ListNode head;

        if (list1.val <= list2.val) {
            curr3 = list1;
            curr1 = curr1.next;
        }
        else {
            curr3 = list2;
            curr2 = curr2.next;
        }

        head = curr3;

        while (curr1 != null && curr2 != null) {
            if (curr1.val < curr2.val) {
                curr3.next = curr1;
                curr1 = curr1.next;
            }
            else {
                curr3.next = curr2;
                curr2 = curr2.next;
            }
            curr3 = curr3.next;
        }

        if (curr1 != null) {
            curr3.next = curr1;
        } else {
            curr3.next = curr2;

        }

        return head;
    }
}