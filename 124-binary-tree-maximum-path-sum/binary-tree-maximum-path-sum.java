class Solution {
    int a=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return a;
    }
    int dfs(TreeNode r) {
        if(r==null) return 0;
        int l=Math.max(0,dfs(r.left));
        int q=Math.max(0,dfs(r.right));
        a=Math.max(a,r.val+l+q);
        return r.val+Math.max(l,q);
    }
}