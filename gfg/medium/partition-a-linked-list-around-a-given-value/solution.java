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