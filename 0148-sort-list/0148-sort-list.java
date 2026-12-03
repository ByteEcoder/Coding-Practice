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
    public ListNode sortList(ListNode head) {
        int n=0;

        if(head==null || head.next==null)
            return head;
        ListNode Temp=new ListNode();
        Temp=head;
        while(Temp!=null)
        {
            Temp=Temp.next;
            n++;
        }

        int j=0;
    
        int[] nums=new int[n];

        while(head!=null)
        {
            nums[j++]=head.val;
            head=head.next;
        }


        divide(nums,0,n-1);
        ListNode dummy =new ListNode(nums[0]);
        ListNode curr=dummy;
        for(int i=1;i<n;i++)
        {
            curr.next=new ListNode(nums[i]);
            curr=curr.next;
        }
        return dummy;

    }

    public void divide(int[] nums, int s, int e)
    {
        if(s>=e) return;
        int m=(s+e)/2;
        divide(nums,s,m);
        divide(nums,m+1,e);

        merge(nums,s,e,m);
    }

    public void merge(int[] nums, int s, int e, int m)
    {
        int temp[]=new int[e-s+1];
        int l=s;
        int r=m+1;
        int idx=0;
        while(l<=m && r<=e)
        {
            if(nums[l]<=nums[r]){
                temp[idx++]=nums[l++];

            }
            else{
                temp[idx++]=nums[r++];
            }

        }

        while(l<=m)
        {
            temp[idx++]=nums[l++];
        }
        while(r<=e)
        {
            temp[idx++]=nums[r++];
        }

        for(int i=s;i<=e;i++)
        {
            nums[i]=temp[i-s];
        }
    }
}