# Insert at Middle of Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the head of a Singly Linked List and a value x. Insert the key in the middle of the linked list.

 **Examples :** 

```
Input: 1->2->4, x = 3
Output: 1->2->3->4
Explanation: 

```

```
Input: 10->20->40->50, x = 30
Output: 10->20->30->40->50
Explanation: 

```

 **Constraints:** 
0 ≤ number of nodes ≤ 105
0 ≤ node->data, x ≤ 103

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T10:21:40.911Z  

```py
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insert-in-middle-of-linked-list/1)