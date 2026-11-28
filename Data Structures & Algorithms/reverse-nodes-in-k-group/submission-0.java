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
        ListNode gpPrev = dummy;

        while (true) {
            ListNode kth = getKth(gpPrev, k);
            if (kth == null) {
                break;
            }
            ListNode gpNext = kth.next;

            ListNode curr = gpPrev.next;
            ListNode prev = kth.next;

            while (curr != gpNext) {
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }

            ListNode tmp = gpPrev.next;
            gpPrev.next = kth;
            gpPrev = tmp;
        }

        return dummy.next;
    }

    private ListNode getKth(ListNode groupPrev, int k) {
        while (groupPrev != null && k > 0) {
            groupPrev = groupPrev.next;
            k--;
        }
        return groupPrev;
    }
}
