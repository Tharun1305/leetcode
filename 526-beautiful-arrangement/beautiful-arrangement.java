class Solution {
    public int countArrangement(int n) {
        int[] dp=new int[1<<n];
        dp[0]=1;
        for(int mask=0;mask<(1<<n);++mask){
            int i=Integer.bitCount(mask)+1;
            for(int v=1;v<=n;++v){
                int bit=1<<(v-1);
                if((mask&bit)==0&&(v%i==0||i%v==0))dp[mask|bit]+=dp[mask];
            }
        }
        return dp[(1<<n)-1];
    }
}