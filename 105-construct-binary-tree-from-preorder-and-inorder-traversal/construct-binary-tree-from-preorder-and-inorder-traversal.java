class Solution {
    int i=0;
    HashMap<Integer,Integer> m=new HashMap<>();
    public TreeNode buildTree(int[] preorder,int[] inorder) {
        for(int j=0;j<inorder.length;++j) m.put(inorder[j],j);
        return build(preorder,0,inorder.length-1);
    }
    TreeNode build(int[] p,int l,int r) {
        if(l>r) return null;
        TreeNode n=new TreeNode(p[i++]);
        int k=m.get(n.val);
        n.left=build(p,l,k-1);
        n.right=build(p,k+1,r);
        return n;
    }
}