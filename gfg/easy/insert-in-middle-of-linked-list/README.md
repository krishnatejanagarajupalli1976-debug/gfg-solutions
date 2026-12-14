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

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T10:17:38.228Z  

```java
/* Structure of a linked list node
class Node {
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
*/

class Solution {
    public Node insertInMiddle(Node head, int x) {
        // code here
        Node temp=head;
        int count=0;
        if(head==null)
        return new Node(x);
        while(temp!=null)
        {
            count++;
            temp=temp.next;
        }
        temp=head;
        int mid=(count-1)/2;
        while(mid>0)
        {
            temp=temp.next;
            mid--;
        }
        Node newNode=new Node(x);
        newNode.next=temp.next;
        temp.next=newNode;
        return head;
        

    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insert-in-middle-of-linked-list/1)