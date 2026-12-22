class Solution {
    public int longestIncreasingPath(int[][] a) {
        int m=a.length,n=a[0].length;
        int[][] d=new int[m][n];
        int[][] x={{0,1},{1,0},{0,-1},{-1,0}};
        int ans=0;
        for(int i=0;i<m;i++) for(int j=0;j<n;j++) ans=Math.max(ans,dfs(a,d,i,j,x));
        return ans;
    }
    int dfs(int[][] a,int[][] d,int i,int j,int[][] x) {
        if(d[i][j]>0) return d[i][j];
        d[i][j]=1;
        for(int[] v:x) {
            int r=i+v[0],c=j+v[1];
            if(r>=0&&r<a.length&&c>=0&&c<a[0].length&&a[r][c]>a[i][j])
                d[i][j]=Math.max(d[i][j],1+dfs(a,d,r,c,x));
        }
        return d[i][j];
    }
}