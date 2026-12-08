# Structure of linked list Node
# class Node:
#   def __init__(self, x):
#       self.data = x
#       self.next = None

class Solution:
    def partition(self, head, x):
        # code here
        less=[]
        equal=[]
        greater=[]
        temp=head
        while temp is not None:
            if temp.data<x:
                less.append(temp.data)
            elif temp.data==x:
                equal.append(temp.data)
            else:
                greater.append(temp.data)
            temp=temp.next
        less.extend(equal)
        less.extend(greater)
        temp2=head
        for i in range(len(less)):
            temp2.data=less[i]
            temp2=temp2.next
        return head