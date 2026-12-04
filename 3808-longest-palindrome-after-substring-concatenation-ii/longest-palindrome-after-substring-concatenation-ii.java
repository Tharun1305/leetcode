class Solution {
    public int longestPalindrome(String s, String t) {
        int n=s.length(),m=t.length(),ans=0;
        int[] ps=new int[n+1],pt=new int[m+1];
        for(int i=0;i<n;++i) {
            int l=i,r=i;
            while(l>=0&&r<n&&s.charAt(l)==s.charAt(r)) {
                int len=r-l+1;
                if(len>ps[l]) ps[l]=len;
                if(len>ans) ans=len;
                --l;
                ++r;
            }
            l=i;
            r=i+1;
            while(l>=0&&r<n&&s.charAt(l)==s.charAt(r)) {
                int len=r-l+1;
                if(len>ps[l]) ps[l]=len;
                if(len>ans) ans=len;
                --l;
                ++r;
            }
        }
        for(int i=0;i<m;++i) {
            int l=i,r=i;
            while(l>=0&&r<m&&t.charAt(l)==t.charAt(r)) {
                int len=r-l+1;
                if(len>pt[r+1]) pt[r+1]=len;
                if(len>ans) ans=len;
                --l;
                ++r;
            }
            l=i;
            r=i+1;
            while(l>=0&&r<m&&t.charAt(l)==t.charAt(r)) {
                int len=r-l+1;
                if(len>pt[r+1]) pt[r+1]=len;
                if(len>ans) ans=len;
                --l;
                ++r;
            }
        }
        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<n;++i) {
            for(int j=m-1;j>=0;--j) {
                if(s.charAt(i)==t.charAt(j)) {
                    int cur=dp[i][j+1]+2;
                    dp[i+1][j]=cur;
                    int extra=ps[i+1]>pt[j]?ps[i+1]:pt[j];
                    if(cur+extra>ans) ans=cur+extra;
                }
            }
        }
        return ans;
    }
}