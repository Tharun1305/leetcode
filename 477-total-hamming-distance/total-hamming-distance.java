class Solution {
    public int totalHammingDistance(int[] nums) {
        int n=nums.length,ans=0;
        for(int b=0;b<30;++b){
            int ones=0,mask=1<<b;
            for(int i=0;i<n;++i)if((nums[i]&mask)!=0)++ones;
            ans+=ones*(n-ones);
        }
        return ans;
    }
}