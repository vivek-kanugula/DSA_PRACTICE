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
    public ListNode rotateRight(ListNode head, int k) {
        
        if(head == null || head.next == null)   
            return head;
        ListNode fast = head , slow = head;
        int n = 1;
        while(fast.next != null)
        {
            n++;
            fast = fast.next;
        }

        k = k%n;
        k = n-k-1;
        while(k > 0)
        {
            k--;
            slow = slow.next;
        }
        fast.next = head;
        head = slow.next;
        slow.next = null;
        return head;
    }
}