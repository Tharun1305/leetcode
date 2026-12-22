class Solution {
    public int rob(TreeNode root) {
        int[] a=dfs(root);
        return Math.max(a[0],a[1]);
    }
    int[] dfs(TreeNode r) {
        if(r==null) return new int[2];
        int[] l=dfs(r.left),q=dfs(r.right);
        return new int[]{r.val+l[1]+q[1],Math.max(l[0],l[1])+Math.max(q[0],q[1])};
    }
}