'''
structure of a linked list node 
class Node:

    def __init__(self, data):
        self.data = data
        self.next = None

'''
class Solution:
    def insertInMiddle(self, head, x):
        #code here
        if head is None:
            return Node(x)
        temp=head
        count=0
        while temp!=None:
            count+=1
            temp=temp.next
        mid=(count-1)//2
        temp=head
        while mid>0:
            temp=temp.next
            mid-=1
        newNode=Node(x)
        newNode.next=temp.next
        temp.next=newNode
        return head