class Solution {
    public int calculateMinimumHP(int[][] d) {
        int m=d.length,n=d[0].length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[n-1]=1;
        for(int i=m-1;i>=0;--i) {
            for(int j=n-1;j>=0;--j) {
                int x=Math.min(dp[j],dp[j+1])-d[i][j];
                dp[j]=Math.max(1,x);
            }
        }
        return dp[0];
    }
}