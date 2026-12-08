class BSTIterator {
    private java.util.Deque<TreeNode> stack;

    public BSTIterator(TreeNode root) {
        this.stack = new java.util.ArrayDeque<>();
        pushLeft(root);
    }

    public int next() {
        TreeNode node = stack.pollLast();
        if (node.right != null) pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.offerLast(node);
            node = node.left;
        }
    }
}