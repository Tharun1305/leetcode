class Solution {
    int prev=-1,ans=Integer.MAX_VALUE;
    public int getMinimumDifference(TreeNode root) {
        dfs(root);
        return ans;
    }
    void dfs(TreeNode node){
        if(node==null)return;
        dfs(node.left);
        if(prev>=0&&node.val-prev<ans)ans=node.val-prev;
        prev=node.val;
        dfs(node.right);
    }
}