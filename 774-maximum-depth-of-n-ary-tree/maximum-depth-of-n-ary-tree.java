class Solution {
    public int maxDepth(Node root) {
        if(root==null)return 0;
        int max=0;
        for(Node c:root.children){
            int d=maxDepth(c);
            if(d>max)max=d;
        }
        return max+1;
    }
}