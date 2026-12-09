class Solution {
    public List<TreeNode> generateTrees(int n) {
        return build(1, n);
    }
    private List<TreeNode> build(int l, int r) {
        List<TreeNode> ans = new ArrayList<>();
        if (l > r) { ans.add(null); return ans; }
        for (int i = l; i <= r; ++i) {
            for (TreeNode left : build(l, i - 1)) {
                for (TreeNode right : build(i + 1, r)) ans.add(new TreeNode(i, left, right));
            }
        }
        return ans;
    }
}