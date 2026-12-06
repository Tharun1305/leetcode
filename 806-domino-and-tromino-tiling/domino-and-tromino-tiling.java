class Solution {
    public int numTilings(int n){
        int mod=1000000007;
        if(n==1) return 1;
        if(n==2) return 2;
        long[] dp=new long[n+1];
        long[] gap=new long[n+1];
        dp[0]=1;dp[1]=1;dp[2]=2;
        gap[1]=0;gap[2]=1;
        for(int i=3;i<=n;++i){
            gap[i]=(gap[i-1]+dp[i-2])%mod;
            dp[i]=(dp[i-1]+dp[i-2]+2*gap[i-1])%mod;
        }
        return (int)dp[n];
    }
}