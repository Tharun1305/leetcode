class Solution {
    public int splitArray(int[] nums,int k) {
        long lo=0,hi=0;
        for(int x:nums){if(x>lo)lo=x;hi+=x;}
        while(lo<hi){
            long mid=lo+(hi-lo)/2,sum=0;
            int parts=1;
            for(int x:nums){if(sum+x>mid){sum=x;parts++;}else sum+=x;}
            if(parts>k)lo=mid+1;else hi=mid;
        }
        return (int)lo;
    }
}