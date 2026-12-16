class Solution {
    public int wiggleMaxLength(int[] nums) {
        int u=1,d=1;
        for(int i=1;i<nums.length;++i) {
            if(nums[i]>nums[i-1]) u=d+1;
            else if(nums[i]<nums[i-1]) d=u+1;
        }
        return nums.length==0?0:Math.max(u,d);
    }
}