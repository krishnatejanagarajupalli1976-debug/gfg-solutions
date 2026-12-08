# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def partition(self, head: ListNode | None, x: int) -> ListNode | None:
        less=[]
        pre=[]
        temp=head
        while temp is not None:
            if temp.val<x:
                less.append(temp.val)
            else:
                pre.append(temp.val)
            temp=temp.next
        temp2=head
        less.extend(pre)
        for i in range(len(less)):
            temp2.val=less[i]
            temp2=temp2.next
        return head
        