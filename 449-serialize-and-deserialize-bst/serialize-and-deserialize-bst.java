public class Codec {
    public String serialize(TreeNode root) {
        if(root==null)return "";
        StringBuilder sb=new StringBuilder();
        ser(root,sb);
        return sb.toString();
    }
    void ser(TreeNode n,StringBuilder sb){
        if(n==null)return;
        sb.append(n.val).append(',');
        ser(n.left,sb);
        ser(n.right,sb);
    }
    public TreeNode deserialize(String data) {
        if(data==null||data.isEmpty())return null;
        int[] idx={0};
        String[] parts=data.split(",");
        return deser(parts,idx,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }
    TreeNode deser(String[] p,int[] idx,int lo,int hi){
        if(idx[0]==p.length)return null;
        int val=Integer.parseInt(p[idx[0]]);
        if(val<lo||val>hi)return null;
        idx[0]=idx[0]+1;
        TreeNode n=new TreeNode(val);
        n.left=deser(p,idx,lo,val);
        n.right=deser(p,idx,val,hi);
        return n;
    }
}