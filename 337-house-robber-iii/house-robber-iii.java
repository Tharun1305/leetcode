class Solution {
    public int rob(TreeNode root) {
        int[] a=dfs(root);
        return Math.max(a[0],a[1]);
    }
    private int[] dfs(TreeNode n) {
        if(n==null) return new int[2];
        int[] l=dfs(n.left),r=dfs(n.right);
        return new int[]{n.val+l[1]+r[1],Math.max(l[0],l[1])+Math.max(r[0],r[1])};
    }
}