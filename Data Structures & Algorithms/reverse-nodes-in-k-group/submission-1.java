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
        ListNode curr = head;
        int ctr = 0;
        while (curr != null && ctr < k) {
            ctr++;
            curr = curr.next;
        }

        if (ctr == k) {
            curr = reverseKGroup(curr, k);
            while (ctr-- > 0) {
                ListNode tmp = head.next;
                head.next = curr;
                
                curr = head;
                head = tmp;
            }
            head = curr;
        }

        return head;
    }
}
