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
    public void reorderList(ListNode head) {
        ListNode temp=head;
        int count=0;
        while(temp!=null)
        {
            count+=1;
            temp=temp.next;
        }
        temp=head;
        int arr[]=new int[count];
        for(int i=0;i<count;i++)
        {
           arr[i]=temp.val;
           temp=temp.next;
        }
        temp=head;
        int i=0;
        int j=arr.length-1;
       while(i<=j)
       {
          temp.val=arr[i];
          temp=temp.next;
          if(i!=j)
          {
            temp.val=arr[j];
            temp=temp.next;
            j--;
          }
          i++;
       }
        
    }
}