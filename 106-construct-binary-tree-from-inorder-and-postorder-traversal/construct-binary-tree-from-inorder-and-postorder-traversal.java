class Solution {
    int i;
    HashMap<Integer,Integer> m=new HashMap<>();
    public TreeNode buildTree(int[] inorder,int[] postorder) {
        i=postorder.length-1;
        for(int j=0;j<inorder.length;++j) m.put(inorder[j],j);
        return build(postorder,0,inorder.length-1);
    }
    TreeNode build(int[] p,int l,int r) {
        if(l>r) return null;
        TreeNode n=new TreeNode(p[i--]);
        int k=m.get(n.val);
        n.right=build(p,k+1,r);
        n.left=build(p,l,k-1);
        return n;
    }
}