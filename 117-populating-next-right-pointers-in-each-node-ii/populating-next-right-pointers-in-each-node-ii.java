class Solution {
    public Node connect(Node root) {
        Node p=root;
        while(p!=null) {
            Node d=new Node(0),t=d;
            while(p!=null) {
                if(p.left!=null) {
                    t.next=p.left;
                    t=t.next;
                }
                if(p.right!=null) {
                    t.next=p.right;
                    t=t.next;
                }
                p=p.next;
            }
            p=d.next;
        }
        return root;
    }
}