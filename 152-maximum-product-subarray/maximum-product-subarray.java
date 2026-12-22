class Solution {
    public int maxProduct(int[] nums) {
        int a=nums[0],b=nums[0],c=nums[0];
        for(int i=1;i<nums.length;++i) {
            if(nums[i]<0) {
                int t=a;
                a=b;
                b=t;
            }
            a=Math.max(nums[i],a*nums[i]);
            b=Math.min(nums[i],b*nums[i]);
            c=Math.max(c,a);
        }
        return c;
    }
}