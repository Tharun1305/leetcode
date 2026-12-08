class Solution {
    private int postIdx;
    Map<Integer, Integer> idxMap;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.postIdx = postorder.length - 1;
        this.idxMap = new java.util.HashMap<>();
        for (int i = 0; i < inorder.length; ++i) {
            idxMap.put(inorder[i], i);
        }
        return build(postorder, 0, inorder.length - 1);
    }
    private TreeNode build(int[] postorder, int left, int right) {
        if (left > right) return null;
        int rootVal = postorder[postIdx--];
        TreeNode root = new TreeNode(rootVal);
        int mid = idxMap.get(rootVal);
        root.right = build(postorder, mid + 1, right);
        root.left = build(postorder, left, mid - 1);
        return root;
    }
}