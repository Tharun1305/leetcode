class Solution {
    public int findMaxForm(String[] strs,int m,int n) {
        int[][] dp=new int[m+1][n+1];
        for(String s:strs){
            int z=0,o=0;
            for(int i=0,len=s.length();i<len;++i){if(s.charAt(i)=='0')++z;else ++o;}
            for(int i=m;i>=z;--i){
                for(int j=n;j>=o;--j){
                    int v=dp[i-z][j-o]+1;
                    if(v>dp[i][j])dp[i][j]=v;
                }
            }
        }
        return dp[m][n];
    }
}