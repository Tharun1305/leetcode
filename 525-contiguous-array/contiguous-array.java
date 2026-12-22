class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length,offset=n,sum=0,ans=0;
        int[] first=new int[2*n+1];
        java.util.Arrays.fill(first,-2);
        first[offset]=-1;
        for(int i=0;i<n;++i){
            sum+=nums[i]==0?-1:1;
            int idx=sum+offset;
            if(first[idx]!=-2){int len=i-first[idx];if(len>ans)ans=len;}
            else first[idx]=i;
        }
        return ans;
    }
}