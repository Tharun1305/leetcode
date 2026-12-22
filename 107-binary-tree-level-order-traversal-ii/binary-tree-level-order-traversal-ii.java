class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> a=new ArrayList<>();
        if(root==null) return a;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int n=q.size();
            List<Integer> b=new ArrayList<>();
            for(int i=0;i<n;++i) {
                TreeNode t=q.poll();
                b.add(t.val);
                if(t.left!=null) q.offer(t.left);
                if(t.right!=null) q.offer(t.right);
            }
            a.add(b);
        }
        Collections.reverse(a);
        return a;
    }
}