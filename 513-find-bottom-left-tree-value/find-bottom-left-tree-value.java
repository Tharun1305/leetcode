class Solution {
    int maxDepth=-1,ans=0;
    public int findBottomLeftValue(TreeNode root) {
        dfs(root,0);
        return ans;
    }
    void dfs(TreeNode node,int d){
        if(node==null)return;
        if(d>maxDepth){maxDepth=d;ans=node.val;}
        dfs(node.left,d+1);
        dfs(node.right,d+1);
    }
}