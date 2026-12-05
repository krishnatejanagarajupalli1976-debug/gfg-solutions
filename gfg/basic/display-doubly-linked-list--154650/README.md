# Doubly Linked List Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given  **head** of a doubly linked list containing n nodes, return a 2D array where:

- The first row contains the elements obtained by traversing the linked list in forward direction.
- The second row contains the elements obtained by traversing the linked list in backward direction.

 **Examples:** 

```
Input: head: 1 <-> 2 <-> 3 <-> 4 <-> 5
 
Output: [[1, 2, 3, 4, 5], [5, 4, 3, 2, 1]]
Explanation: After traversing forward the linked list will look like 1 -> 2 -> 3 -> 4 -> 5 and from backward will 5 -> 4 -> 3 -> 2 -> 1.

```

```
Input: head: 34 <-> 22
 
Output: [[34, 22], [22, 34]]
Explanation: After traversing forward the linked list will look like 34 -> 22 and from backward will 22 -> 34.
```

 **Constraints:** 
1 ≤ n ≤ 105
0 ≤ data of nodes ≤ 105

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T14:00:51.686Z  

```py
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/display-doubly-linked-list--154650/1)