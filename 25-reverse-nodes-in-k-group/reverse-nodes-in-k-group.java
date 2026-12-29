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
        
        ListNode temp = head , prevnode = null , nextnode = null , newhead = null, kthnode = null;
        while(temp != null)
        {
            kthnode = kth(temp,k);
            if(kthnode == null)
            {
                if(prevnode != null)
                    prevnode.next = temp;
                break;
            }
            nextnode = kthnode.next;
            kthnode.next = null;
            newhead = reverse(temp);
            if(temp == head)
                head = newhead;
            else
                prevnode.next = kthnode;
            prevnode = temp;
            temp = nextnode;
        }
        return head;
    }
    public ListNode kth(ListNode head,int k)
    {
        ListNode temp = head;
        while(temp != null && k>1)
        {
            temp = temp.next;
            k--;
        }
        return temp;
    }
    public ListNode reverse(ListNode head)
    {
        ListNode temp = head , prev = null , next = null;
        while(temp != null)
        {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        return prev;
    }
}