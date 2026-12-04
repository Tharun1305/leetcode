
class Solution {
    private long[] sum;
    private int lower,upper;

    public int countRangeSum(int[] nums,int lower,int upper) {
        this.lower=lower;
        this.upper=upper;
        sum=new long[nums.length+1];
        for(int i=0;i<nums.length;++i) sum[i+1]=sum[i]+nums[i];
        return mergeSort(0,nums.length);
    }

    private int mergeSort(int low,int high) {
        if(low>=high) return 0;
        int mid=low+(high-low)/2;
        int ans=mergeSort(low,mid)+mergeSort(mid+1,high);
        int j=mid+1,k=mid+1;
        for(int i=low;i<=mid;++i) {
            while(j<=high&&sum[j]-sum[i]<lower) ++j;
            while(k<=high&&sum[k]-sum[i]<=upper) ++k;
            ans+=k-j;
        }
        long[] temp=new long[high-low+1];
        int i=low,r=0;
        j=mid+1;
        while(i<=mid&&j<=high)
            temp[r++]=sum[i]<=sum[j]?sum[i++]:sum[j++];
        while(i<=mid) temp[r++]=sum[i++];
        while(j<=high) temp[r++]=sum[j++];
        for(i=0;i<temp.length;++i) sum[low+i]=temp[i];
        return ans;
    }
}
