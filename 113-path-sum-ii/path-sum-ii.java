class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> b=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root,int targetSum) {
        dfs(root,targetSum);
        return a;
    }
    void dfs(TreeNode r,int s) {
        if(r==null) return;
        b.add(r.val);
        s-=r.val;
        if(r.left==null&&r.right==null&&s==0) a.add(new ArrayList<>(b));
        dfs(r.left,s);
        dfs(r.right,s);
        b.remove(b.size()-1);
    }
}