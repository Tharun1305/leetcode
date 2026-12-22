class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int x:nums)sum+=x;
        if((sum&1)!=0)return false;
        int target=sum>>1;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for(int x:nums){for(int s=target;s>=x;s--){if(dp[s-x])dp[s]=true;}if(dp[target])return true;}
        return dp[target];
    }
}