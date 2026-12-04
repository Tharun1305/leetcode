class Solution {
    public int countLocalMaximums(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length,ans=0;
        int[][] p=new int[n+1][m+1];
        for(int x=1;x<=200;++x) {
            for(int i=1;i<=n;++i) {
                for(int j=1;j<=m;++j) {
                    int v=matrix[i-1][j-1]>x?1:0;
                    p[i][j]=v+p[i-1][j]+p[i][j-1]-p[i-1][j-1];
                }
            }
            for(int i=0;i<n;++i) {
                for(int j=0;j<m;++j) {
                    if(matrix[i][j]!=x) continue;
                    int a=Math.max(0,i-x),b=Math.max(0,j-x);
                    int c=Math.min(n-1,i+x),d=Math.min(m-1,j+x);
                    int cnt=p[c+1][d+1]-p[a][d+1]-p[c+1][b]+p[a][b];
                    if(i-x>=0&&j-x>=0&&matrix[i-x][j-x]>x) --cnt;
                    if(i-x>=0&&j+x<m&&matrix[i-x][j+x]>x) --cnt;
                    if(i+x<n&&j-x>=0&&matrix[i+x][j-x]>x) --cnt;
                    if(i+x<n&&j+x<m&&matrix[i+x][j+x]>x) --cnt;
                    if(cnt==0) ++ans;
                }
            }
        }
        return ans;
    }
}