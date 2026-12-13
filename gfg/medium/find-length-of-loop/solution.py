''' Structure of Linked List Node
class Node:
    def __init__(self, data): 
        self.data = data
        self.next = None
'''
class Solution:
    def lengthOfLoop(self, head):
        #code here
        slow=head
        fast=head
        while fast!=None and fast.next!=None:
            
            slow=slow.next
            fast=fast.next.next
            if slow==fast:
                return self.findlength(slow,fast)
        return 0
        
    def findlength(self,slow,fast):
        cnt=1
        fast=fast.next
        while slow!=fast:
            cnt+=1
            fast=fast.next
        return cnt