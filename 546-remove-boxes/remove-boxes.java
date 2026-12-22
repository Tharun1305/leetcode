class Solution {
    int[][][] dp;
    public int removeBoxes(int[] boxes) {
        int n=boxes.length;
        dp=new int[n][n][n];
        return dfs(boxes,0,n-1,0);
    }
    int dfs(int[] b,int l,int r,int k){
        if(l>r)return 0;
        if(dp[l][r][k]!=0)return dp[l][r][k];
        int l0=l,k0=k;
        while(l+1<=r&&b[l+1]==b[l]){++l;++k;}
        int ans=(k+1)*(k+1)+dfs(b,l+1,r,0);
        for(int m=l+1;m<=r;++m){
            if(b[m]==b[l]){
                int cur=dfs(b,l+1,m-1,0)+dfs(b,m,r,k+1);
                if(cur>ans)ans=cur;
            }
        }
        return dp[l0][r][k0]=ans;
    }
}