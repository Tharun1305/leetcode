class Solution {
    public int arrayNesting(int[] nums) {
        int n=nums.length,ans=0;
        for(int i=0;i<n;++i){
            if(nums[i]<0)continue;
            int cur=i,len=0;
            while(nums[cur]>=0){
                int nxt=nums[cur];
                nums[cur]=-1;
                cur=nxt;
                ++len;
            }
            if(len>ans)ans=len;
        }
        return ans;
    }
}