class Solution {
    int ans=0;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return ans;
    }
    int dfs(TreeNode node){
        if(node==null)return 0;
        int l=dfs(node.left),r=dfs(node.right);
        if(l+r>ans)ans=l+r;
        return 1+(l>r?l:r);
    }
}