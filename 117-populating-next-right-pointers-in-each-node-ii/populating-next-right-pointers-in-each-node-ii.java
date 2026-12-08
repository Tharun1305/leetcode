class Solution {
    public Node connect(Node root) {
        if (root == null) return null;
        Node curr = root;
        while (curr != null) {
            Node dummy = new Node(0);
            Node tail = dummy;
            for (Node p = curr; p != null; p = p.next) {
                if (p.left != null) {
                    tail.next = p.left;
                    tail = tail.next;
                }
                if (p.right != null) {
                    tail.next = p.right;
                    tail = tail.next;
                }
            }
            curr = dummy.next;
        }
        return root;
    }
}
