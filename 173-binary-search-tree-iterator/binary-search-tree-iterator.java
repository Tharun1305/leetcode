class BSTIterator {
    Stack<TreeNode> s=new Stack<>();
    public BSTIterator(TreeNode root) {
        push(root);
    }
    void push(TreeNode r) {
        while(r!=null) {
            s.push(r);
            r=r.left;
        }
    }
    public int next() {
        TreeNode n=s.pop();
        push(n.right);
        return n.val;
    }
    public boolean hasNext() {
        return !s.isEmpty();
    }
}