''' Structure of doubly linked list Node
  class Node:
      def __init__(self, x):
          self.data = x
          self.next = None
          self.prev = None
'''
class Solution:
    def displayList(self, head):
        # code here
        front=[]
        back=[]
        res=[]
        temp=head
        while temp!=None:
            front.append(temp.data)
            temp=temp.next
        temp=head
        while temp.next!=None:
            temp=temp.next
        while temp!=None:
            back.append(temp.data)
            temp=temp.prev
        res.append(front)
        res.append(back)
        return res