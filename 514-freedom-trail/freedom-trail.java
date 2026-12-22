class Solution {
    public int findRotateSteps(String ring,String key) {
        int n=ring.length(),m=key.length();
        int[][] pos=new int[26][n];
        int[] cnt=new int[26];
        for(int i=0;i<n;++i){int c=ring.charAt(i)-'a';pos[c][cnt[c]++]=i;}
        int[] dp=new int[n];
        int c0=key.charAt(0)-'a';
        for(int k=0;k<cnt[c0];++k){
            int p=pos[c0][k];
            int d=p<n-p?p:n-p;
            dp[p]=d+1;
        }
        for(int i=1;i<m;++i){
            int[] ndp=new int[n];
            java.util.Arrays.fill(ndp,Integer.MAX_VALUE/2);
            int cur=key.charAt(i)-'a',prev=key.charAt(i-1)-'a';
            for(int k=0;k<cnt[cur];++k){
                int p=pos[cur][k];
                for(int j=0;j<cnt[prev];++j){
                    int q=pos[prev][j];
                    int diff=Math.abs(p-q);
                    int d=diff<n-diff?diff:n-diff;
                    int val=dp[q]+d+1;
                    if(val<ndp[p])ndp[p]=val;
                }
            }
            dp=ndp;
        }
        int ans=Integer.MAX_VALUE;
        int last=key.charAt(m-1)-'a';
        for(int k=0;k<cnt[last];++k){
            int v=dp[pos[last][k]];
            if(v<ans)ans=v;
        }
        return ans;
    }
}