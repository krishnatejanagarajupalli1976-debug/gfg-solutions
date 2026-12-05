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