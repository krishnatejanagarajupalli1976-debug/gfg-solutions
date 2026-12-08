# Partition List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list and a value `x`, partition it such that all nodes  **less than**  `x` come before nodes  **greater than or equal**  to `x`.

You should  **preserve**  the original relative order of the nodes in each of the two partitions.

 

 **Example 1:** 

```
Input: head = [1,4,3,2,5,2], x = 3
Output: [1,2,2,4,3,5]

```

 **Example 2:** 

```
Input: head = [2,1], x = 2
Output: [1,2]

```

 

 **Constraints:** 

- The number of nodes in the list is in the range [0, 200].
- -100 <= Node.val <= 100
- -200 <= x <= 200

## Solution

**Language:** Python  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 19 MB (beats 90.21%)  
**Submitted:** 2026-12-08T17:12:51.018Z  

```py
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
        
```

---

[View on LeetCode](https://leetcode.com/problems/partition-list/)