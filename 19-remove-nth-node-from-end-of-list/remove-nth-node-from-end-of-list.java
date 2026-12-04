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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode newnode = new ListNode(0,head);
        ListNode temp = newnode;
        ListNode prev = newnode;

        for(int i = 0; i < n; i++) // 0 - 1 , 1 - 2, 2 - 3
        {
            temp = temp.next;
        } 

        while(temp.next != null)
        {
            temp = temp.next;
            prev = prev.next;
        }

        prev.next = prev.next.next;
        return newnode.next;
    }
}