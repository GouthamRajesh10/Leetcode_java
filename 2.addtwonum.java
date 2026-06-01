/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode output = new ListNode(0);
        int temp = 0;
        int remainder = 0;
        int quotient = 0;
        ListNode dummy = output;
        while (l1 != null || l2 != null || quotient != 0) {
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;
            temp = x + y + quotient;
            remainder = temp % 10;
            quotient = temp / 10;
            dummy.next = new ListNode(remainder);
            dummy = dummy.next;
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
        output = output.next;
        return output;
    }
}