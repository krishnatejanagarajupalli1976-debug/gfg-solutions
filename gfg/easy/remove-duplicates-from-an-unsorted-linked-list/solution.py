''' Structure of linked list Node
class Node:
    def __init__(self, data):   # data -> value stored in node
        self.data = data
        self.next = None

'''
class Solution:
    def removeDuplicates(self, head):
        # code here
        seen=set()
        temp=head
        prev=None
        while temp!=None:
            if temp.data in seen:
                prev.next=temp.next
            else:
                seen.add(temp.data)
                prev=temp
            temp=temp.next
        return head