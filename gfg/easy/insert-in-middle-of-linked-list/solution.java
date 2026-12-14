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