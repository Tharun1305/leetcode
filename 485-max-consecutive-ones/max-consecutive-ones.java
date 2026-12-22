class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cur=0,ans=0;
        for(int i=0,n=nums.length;i<n;++i){
            if(nums[i]==1){++cur;if(cur>ans)ans=cur;}
            else cur=0;
        }
        return ans;
    }
}