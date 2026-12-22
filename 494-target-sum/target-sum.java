class Solution {
    public int findTargetSumWays(int[] nums,int target) {
        int sum=0;
        for(int x:nums)sum+=x;
        if(sum<Math.abs(target)||((sum+target)&1)==1)return 0;
        int p=(sum+target)>>1;
        int[] dp=new int[p+1];
        dp[0]=1;
        for(int x:nums){
            for(int i=p;i>=x;--i)dp[i]+=dp[i-x];
        }
        return dp[p];
    }
}