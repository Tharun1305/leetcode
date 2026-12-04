
class Solution {
    public int canSplit(int[] nums,int mid) {
        int count=1,sum=0;
        for(int val:nums) {
            if(sum+val<=mid) sum+=val;
            else {
                ++count;
                sum=val;
            }
        }
        return count;
    }

    public int splitArray(int[] nums,int k) {
        int low=0,high=0;
        for(int val:nums) {
            low=Math.max(low,val);
            high+=val;
        }
        while(low<=high) {
            int mid=low+(high-low)/2;
            if(canSplit(nums,mid)<=k) high=mid-1;
            else low=mid+1;
        }
        return low;
    }
}
