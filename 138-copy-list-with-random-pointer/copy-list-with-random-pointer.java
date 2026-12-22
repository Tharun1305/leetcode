class Solution {
    public Node copyRandomList(Node head) {
        if(head==null) return null;
        Node p=head;
        while(p!=null) {
            Node n=new Node(p.val);
            n.next=p.next;
            p.next=n;
            p=n.next;
        }
        p=head;
        while(p!=null) {
            if(p.random!=null) p.next.random=p.random.next;
            p=p.next.next;
        }
        Node d=new Node(0),t=d;
        p=head;
        while(p!=null) {
            t.next=p.next;
            t=t.next;
            p.next=p.next.next;
            p=p.next;
        }
        return d.next;
    }
}