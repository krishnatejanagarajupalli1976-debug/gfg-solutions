# Partition Linked List Around Value

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the head of a linked list and an integer  **x**, rearrange the list such that:
- All nodes with values less than x appear first,
- Followed by equal to x,
- Followed by greater than x.
The relative order of nodes within each partition must remain unchanged, and the rearrangement should be performed in-place.
 
 **Examples:** 

```
Input: head: 1->4->2->10, x = 3
 
Output: 1->2->4->10

Explanation: Nodes with value less than 3 come first, then equal to 3 and then greater than 3.
```

```
Input: head: 1->4->3->2->5->2->3, x = 3
 
Output: 1->2->2->3->3->4->5
 
Explanation: Nodes with a value less than 3 come first, then equal to 3 and then greater than 3.

```

 **Constraints:** 
1 ≤ size of linked list ≤ 105
1 ≤ data of node ≤ 105
1 ≤ x ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T16:46:22.348Z  

```java
/* Structure of linked list Node
class Node {
  public:
    int data;
    Node* next;

    Node(int x) {
        data = x;
        next = null;
    }
};
*/
class Solution {
    public Node partition(Node head, int x) {
        // code here
        ArrayList<Integer> less=new ArrayList<>();
                ArrayList<Integer> equal=new ArrayList<>();
        ArrayList<Integer> greater=new ArrayList<>();
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data<x)
            {
                less.add(temp.data);
            }
            else if(temp.data==x)
            {
                equal.add(temp.data);
            }
            else
            {
                greater.add(temp.data);
            }
            temp=temp.next;
        }
        less.addAll(equal);
        less.addAll(greater);
        Node temp2=head;
        for(int i=0;i<less.size();i++)
        {
            temp2.data=less.get(i);
            temp2=temp2.next;
        }
        return head;
        

        
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/partition-a-linked-list-around-a-given-value/1)