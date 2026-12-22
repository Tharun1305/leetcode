class Solution {
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int[] dp=new int[n];
        for(int i=n-1;i>=0;--i){
            dp[i]=1;
            int prev=0;
            char ci=s.charAt(i);
            for(int j=i+1;j<n;++j){
                int tmp=dp[j];
                if(ci==s.charAt(j))dp[j]=prev+2;
                else if(dp[j-1]>dp[j])dp[j]=dp[j-1];
                prev=tmp;
            }
        }
        return dp[n-1];
    }
}