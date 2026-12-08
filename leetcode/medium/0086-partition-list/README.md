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

**Language:** Java  
**Runtime:** 1 ms (beats 8.80%)  
**Memory:** 42.5 MB (beats 99.74%)  
**Submitted:** 2026-12-08T17:08:29.638Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/partition-list/)