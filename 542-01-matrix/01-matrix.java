class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length,n=mat[0].length,inf=m+n;
        int[][] d=new int[m][n];
        for(int i=0;i<m;++i)for(int j=0;j<n;++j){
            if(mat[i][j]==0)d[i][j]=0;
            else{
                int up=i>0?d[i-1][j]:inf;
                int left=j>0?d[i][j-1]:inf;
                d[i][j]=Math.min(up,left)+1;
            }
        }
        for(int i=m-1;i>=0;--i)for(int j=n-1;j>=0;--j){
            int down=i<m-1?d[i+1][j]:inf;
            int right=j<n-1?d[i][j+1]:inf;
            d[i][j]=Math.min(d[i][j],Math.min(down,right)+1);
        }
        return d;
    }
}