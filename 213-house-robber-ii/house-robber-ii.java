class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(solve(nums,0,n-2),solve(nums,1,n-1));
    }
    int solve(int[] a,int l,int r) {
        int x=0,y=0;
        for(int i=l;i<=r;++i){
            int z=Math.max(y,x+a[i]);
            x=y;
            y=z;
        }
        return y;
    }
}