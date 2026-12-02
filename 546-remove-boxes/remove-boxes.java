class Solution {
    int[][][] dp;
    int[] a,c;
    public int removeBoxes(int[] b) {
        int n=b.length,m=0;
        a=new int[n];
        c=new int[n];
        for(int x:b) {
            if(m>0&&a[m-1]==x) ++c[m-1];
            else {
                a[m]=x;
                c[m++]=1;
            }
        }
        dp=new int[m][m][n+1];
        return dfs(0,m-1,0);
    }
    int dfs(int l,int r,int k) {
        if(l>r) return 0;
        if(dp[l][r][k]>0) return dp[l][r][k];
        int t=c[r]+k;
        int res=dfs(l,r-1,0)+t*t;
        for(int i=l;i<r;++i) {
            if(a[i]==a[r]) {
                res=Math.max(res,dfs(l,i,t)+dfs(i+1,r-1,0));
            }
        }
        return dp[l][r][k]=res;
    }
}