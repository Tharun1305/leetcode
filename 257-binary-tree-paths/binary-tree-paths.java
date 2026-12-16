class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> r=new ArrayList<>();
        dfs(root,"",r);
        return r;
    }
    void dfs(TreeNode n,String s,List<String> r) {
        if(n==null) return;
        s+=n.val;
        if(n.left==null&&n.right==null) r.add(s);
        else {
            s+="->";
            dfs(n.left,s,r);
            dfs(n.right,s,r);
        }
    }
}