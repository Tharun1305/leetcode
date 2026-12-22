class Solution {
    public boolean canCross(int[] stones) {
        int n=stones.length;
        boolean[][] dp=new boolean[n][n+1];
        dp[0][1]=true;
        for(int i=1;i<n;++i){
            for(int j=i-1;j>=0;--j){
                int d=stones[i]-stones[j];
                if(d>j+1) break;
                if(dp[j][d]){
                    dp[i][d]=true;
                    dp[i][d+1]=true;
                    if(d-1>0) dp[i][d-1]=true;
                    if(i==n-1) return true;
                }
            }
        }
        return false;
    }
}