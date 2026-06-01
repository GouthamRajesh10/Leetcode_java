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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp1 = head;
        ListNode temp2 = head;
        int count = 0;
        if (temp1.next == null) {
            return null;
        }
        while (temp2.next != null) {
            count++;
            temp2 = temp2.next;
            if (count > n) {
                temp1 = temp1.next;
            }
        }
        if (count < n) {
            head = head.next;
            return head;
        }
        temp1.next = temp1.next.next;
        return head;
    }
}