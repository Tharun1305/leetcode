class Solution {
    TreeNode a=null,b=null,p=null;
    public void recoverTree(TreeNode root) {
        dfs(root);
        int t=a.val;
        a.val=b.val;
        b.val=t;
    }
    void dfs(TreeNode r) {
        if(r==null) return;
        dfs(r.left);
        if(p!=null&&p.val>r.val) {
            if(a==null) a=p;
            b=r;
        }
        p=r;
        dfs(r.right);
    }
}