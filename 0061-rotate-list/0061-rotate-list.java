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
        
        if(head==null||head.next==null)
            return head;
        int count=0;
        ListNode tail=head;

        while(tail.next!=null)
        {
            count++;
            tail=tail.next;
        }
        count++;
        k=k%count;
        if(k==0) return head;

        tail.next=head;
        ListNode new_head=new ListNode();
        for(int i=0;i<count-k;i++)
        {
            tail=tail.next;
        }
        new_head=tail.next;
        tail.next=null;

        return new_head;
        

    }
}