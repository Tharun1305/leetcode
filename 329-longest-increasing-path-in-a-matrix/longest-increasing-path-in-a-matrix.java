
class Solution {
    public int getLongestPath(int i,int j,int[][] matrix,int[][] cache) {
        if(cache[i][j]!=0) return cache[i][j];
        int max=0,val=matrix[i][j];
        if(i+1<matrix.length&&matrix[i+1][j]>val) max=Math.max(max,getLongestPath(i+1,j,matrix,cache));
        if(i-1>=0&&matrix[i-1][j]>val) max=Math.max(max,getLongestPath(i-1,j,matrix,cache));
        if(j+1<matrix[0].length&&matrix[i][j+1]>val) max=Math.max(max,getLongestPath(i,j+1,matrix,cache));
        if(j-1>=0&&matrix[i][j-1]>val) max=Math.max(max,getLongestPath(i,j-1,matrix,cache));
        return cache[i][j]=1+max;
    }

    public int longestIncreasingPath(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length,ans=0;
        int[][] cache=new int[n][m];
        for(int i=0;i<n;++i)
            for(int j=0;j<m;++j)
                ans=Math.max(ans,getLongestPath(i,j,matrix,cache));
        return ans;
    }
}
