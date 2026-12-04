class Solution {
    public String lexicographicallySmallestString(String s) {
        int n=s.length();
        boolean[][] rem=new boolean[n+1][n+1];
        for(int i=0;i<=n;++i) rem[i][i]=true;
        for(int len=2;len<=n;++len) {
            for(int i=0;i+len<=n;++i) {
                int j=i+len;
                for(int k=i+1;k<j;k+=2) {
                    if(rem[i+1][k]&&rem[k+1][j]&&isAdj(s.charAt(i),s.charAt(k))) {
                        rem[i][j]=true;
                        break;
                    }
                }
            }
        }
        String[] dp=new String[n+1];
        dp[n]="";
        for(int i=n-1;i>=0;--i) {
            String ans=s.charAt(i)+dp[i+1];
            for(int k=i+1;k<n;k+=2) {
                if(rem[i+1][k]&&isAdj(s.charAt(i),s.charAt(k))) {
                    if(dp[k+1].compareTo(ans)<0) ans=dp[k+1];
                }
            }
            dp[i]=ans;
        }
        return dp[0];
    }
    private boolean isAdj(char a,char b) {
        int d=Math.abs(a-b);
        return d==1||d==25;
    }
}