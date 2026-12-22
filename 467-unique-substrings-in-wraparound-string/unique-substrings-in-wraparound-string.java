class Solution {
    public int findSubstringInWraproundString(String s) {
        int[] dp=new int[26];
        int len=0;
        for(int i=0,n=s.length();i<n;++i){
            int c=s.charAt(i)-'a';
            if(i>0&&(c-(s.charAt(i-1)-'a')+26)%26==1)++len;
            else len=1;
            if(len>dp[c])dp[c]=len;
        }
        int ans=0;
        for(int i=0;i<26;++i)ans+=dp[i];
        return ans;
    }
}