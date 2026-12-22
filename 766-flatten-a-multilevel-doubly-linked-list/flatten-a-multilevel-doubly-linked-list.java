class Solution {
    public Node flatten(Node head) {
        Node cur=head;
        while(cur!=null){
            if(cur.child!=null){
                Node nxt=cur.next,tail=cur.child;
                while(tail.next!=null)tail=tail.next;
                cur.next=cur.child;
                cur.child.prev=cur;
                cur.child=null;
                tail.next=nxt;
                if(nxt!=null)nxt.prev=tail;
            }
            cur=cur.next;
        }
        return head;
    }
}