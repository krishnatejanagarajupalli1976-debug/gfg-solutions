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
    public ListNode partition(ListNode head, int x) {
        ArrayList<Integer> less=new ArrayList<>();
        ArrayList<Integer> pre=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null)
        {
            if(temp.val<x)
            {
                less.add(temp.val);
            }
            else
            {
                pre.add(temp.val);
            }
            temp=temp.next;
        }
        less.addAll(pre);
        ListNode temp2=head;
        for(int i=0;i<less.size();i++)
        {
            temp2.val=less.get(i);
            temp2=temp2.next;
        }
        return head;
        
    }
}