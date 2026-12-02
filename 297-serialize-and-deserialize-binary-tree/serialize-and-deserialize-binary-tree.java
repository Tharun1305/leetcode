public class Codec {
    public String serialize(TreeNode root) {
        if(root==null) return "N,";
        return root.val+","+serialize(root.left)+serialize(root.right);
    }

    int i;

    public TreeNode deserialize(String data) {
        String[] a=data.split(",");
        i=0;
        return build(a);
    }

    TreeNode build(String[] a) {
        if(a[i].equals("N")) {
            ++i;
            return null;
        }
        TreeNode n=new TreeNode(Integer.parseInt(a[i++]));
        n.left=build(a);
        n.right=build(a);
        return n;
    }
}