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

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T13:54:44.757Z  

```java
/* Structure of doubly linked list Node
class Node {
  public int data;
  public Node next;
  public Node prev;

  public Node(int x) {
      data = x;
      next = null;
      prev = null;
  }
};*/
class Solution {
    public List<List<Integer>> displayList(Node head) {
        // code here
        List<Integer> front =new ArrayList<>();
        List<Integer> back=new ArrayList<>();
        List<List<Integer>> res=new ArrayList<>();
        Node temp=head;
        //forward
        while(temp!=null)
        {
            front.add(temp.data);
            temp=temp.next;
        }
        temp=head;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        //back
        while(temp!=null)
        {
            back.add(temp.data);
            temp=temp.prev;
        }
        res.add(front);
        res.add(back);
        return res;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/display-doubly-linked-list--154650/1)