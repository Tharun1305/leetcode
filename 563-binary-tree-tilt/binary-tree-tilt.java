class Solution {
    int ans=0;
    public int findTilt(TreeNode root) {
        dfs(root);
        return ans;
    }
    int dfs(TreeNode node){
        if(node==null)return 0;
        int l=dfs(node.left),r=dfs(node.right);
        ans+=Math.abs(l-r);
        return l+r+node.val;
    }
}