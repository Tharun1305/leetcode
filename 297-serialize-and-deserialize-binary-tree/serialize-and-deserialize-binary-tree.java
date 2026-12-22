public class Codec {
    public String serialize(TreeNode root) {
        if(root==null) return "#";
        return root.val+","+serialize(root.left)+","+serialize(root.right);
    }

    public TreeNode deserialize(String data) {
        Queue<String> q=new LinkedList<>(Arrays.asList(data.split(",")));
        return build(q);
    }

    private TreeNode build(Queue<String> q) {
        String s=q.poll();
        if(s.equals("#")) return null;
        TreeNode r=new TreeNode(Integer.parseInt(s));
        r.left=build(q);
        r.right=build(q);
        return r;
    }
}