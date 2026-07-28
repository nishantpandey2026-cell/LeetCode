/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode prev=head;
        if(head==null)
        {
            return false;
        }
        if(head.next==null)
        {
            return false;
        }
        ListNode temp=head.next;
       while(temp!=null && temp.next!=null)
       {
           prev=prev.next;
           temp=temp.next.next;
           if(prev==temp)
           {
              return true;
           }
       }
        return false;
    }
}