class Solution {
    public int maximalSquare(char[][] matrix) {
        int m=matrix.length,n=matrix[0].length,ans=0;
        int[] dp=new int[n+1];
        for(int i=1;i<=m;++i){
            int prev=0;
            for(int j=1;j<=n;++j){
                int temp=dp[j];
                if(matrix[i-1][j-1]=='1'){
                    dp[j]=1+Math.min(prev,Math.min(dp[j-1],dp[j]));
                    ans=Math.max(ans,dp[j]);
                }else dp[j]=0;
                prev=temp;
            }
        }
        return ans*ans;
    }
}