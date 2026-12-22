class Solution {
    public Node construct(int[][] grid) {
        return build(grid,0,0,grid.length);
    }
    Node build(int[][] g,int r,int c,int n){
        if(n==1)return new Node(g[r][c]==1,true);
        int h=n>>1;
        Node tl=build(g,r,c,h),tr=build(g,r,c+h,h),bl=build(g,r+h,c,h),br=build(g,r+h,c+h,h);
        if(tl.isLeaf&&tr.isLeaf&&bl.isLeaf&&br.isLeaf&&tl.val==tr.val&&tr.val==bl.val&&bl.val==br.val)return new Node(tl.val,true);
        return new Node(false,false,tl,tr,bl,br);
    }
}