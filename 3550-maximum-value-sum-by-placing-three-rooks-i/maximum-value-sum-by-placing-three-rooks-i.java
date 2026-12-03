class Solution {
    public long maximumValueSum(int[][] board) {
        int m=board.length,n=board[0].length;
        long[][] v=new long[m][3];
        int[][] c=new int[m][3];
        for(int i=0;i<m;++i) {
            Arrays.fill(v[i],Long.MIN_VALUE);
            for(int j=0;j<n;++j) {
                long x=board[i][j];
                for(int k=0;k<3;++k) {
                    if(x>v[i][k]) {
                        for(int z=2;z>k;--z) {
                            v[i][z]=v[i][z-1];
                            c[i][z]=c[i][z-1];
                        }
                        v[i][k]=x;
                        c[i][k]=j;
                        break;
                    }
                }
            }
        }
        long ans=Long.MIN_VALUE;
        for(int i=0;i<m;++i)
            for(int j=i+1;j<m;++j)
                for(int k=j+1;k<m;++k)
                    for(int a=0;a<3;++a)
                        for(int b=0;b<3;++b)
                            for(int d=0;d<3;++d)
                                if(c[i][a]!=c[j][b]&&c[i][a]!=c[k][d]&&c[j][b]!=c[k][d])
                                    ans=Math.max(ans,v[i][a]+v[j][b]+v[k][d]);
        return ans;
    }
}