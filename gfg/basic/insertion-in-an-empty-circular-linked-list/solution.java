/*class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}*/
class Solution {
    public Node insertIntoEmpty(Node last, int data) {
        // code here
        Node newnode=new Node(data);
        newnode.next=newnode;
        newnode.data=data;
        last=newnode;
        return last;
    }
}
