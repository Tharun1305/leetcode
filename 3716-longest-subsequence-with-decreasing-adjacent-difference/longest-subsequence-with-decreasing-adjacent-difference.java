class Solution {
    public int longestSubsequence(int[] nums) {
        int m=300,ans=1;
        int[][] d=new int[m+1][m+1];
        for(int x:nums) {
            for(int y=1;y<=m;++y) {
                int z=Math.abs(x-y);
                d[x][z]=Math.max(d[x][z],d[y][z]+1);
            }
            for(int j=m-1;j>=0;--j)
                d[x][j]=Math.max(d[x][j],d[x][j+1]);
            ans=Math.max(ans,d[x][0]);
        }
        return ans;
    }
}