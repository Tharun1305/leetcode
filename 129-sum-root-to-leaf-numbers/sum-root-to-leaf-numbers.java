class Solution {
    int a=0;
    public int sumNumbers(TreeNode root) {
        dfs(root,0);
        return a;
    }
    void dfs(TreeNode r,int n) {
        if(r==null) return;
        n=n*10+r.val;
        if(r.left==null&&r.right==null) {
            a+=n;
            return;
        }
        dfs(r.left,n);
        dfs(r.right,n);
    }
}