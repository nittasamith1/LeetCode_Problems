/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node curr = head;
        Node newNode = new Node(0);
        Node dummy = newNode;

        while(curr!=null){
            Node node = new Node(curr.val);
            node.next = curr.next;
            curr.next = node;
            curr = curr.next.next;
        }
        curr = head;
        while(curr!=null){
            Node copy = curr.next;
            if(curr.random!=null){
            copy.random = curr.random.next;}
            else{
                copy.random=null;
            }
            curr = curr.next.next;
        }
        curr = head;

        while(curr!=null){
            Node copy = curr.next;
            dummy.next = copy;
            dummy = dummy.next;
            
            curr.next = copy.next;
            if(copy.next!=null){
                copy = copy.next.next;
            }
            curr = curr.next;
        }
        return newNode.next;
    }
}