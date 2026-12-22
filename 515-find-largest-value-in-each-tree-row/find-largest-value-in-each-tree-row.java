class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        dfs(root,0,ans);
        return ans;
    }
    void dfs(TreeNode node,int d,List<Integer> ans){
        if(node==null)return;
        if(d==ans.size())ans.add(node.val);
        else if(node.val>ans.set(d,ans.get(d))){}
        if(node.val>ans.get(d))ans.set(d,node.val);
        dfs(node.left,d+1,ans);
        dfs(node.right,d+1,ans);
    }
}