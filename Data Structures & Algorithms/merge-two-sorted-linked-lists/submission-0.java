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
        ListNode mergedList = new ListNode();
        ListNode curr = mergedList;

        while (list1 != null && list2 != null) {

            //Compare values
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }

            curr = curr.next;
        }

        // Edge Case: list 2 becomes null but list 1 still has values;

        if (list1 != null) {
            curr.next = list1;
        }

        // Edge Case: list 1 becomes null but list 2 still has values;

        if (list2 != null) {
            curr.next = list2;
        }

        //return the list from dummy node
        return mergedList.next;
    }
}