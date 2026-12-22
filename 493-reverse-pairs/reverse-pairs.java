class Solution {
    public int reversePairs(int[] nums) {
        int n=nums.length;
        return mergeSort(nums,new int[n],0,n-1);
    }
    int mergeSort(int[] nums,int[] tmp,int l,int r){
        if(l>=r)return 0;
        int m=(l+r)>>>1;
        int cnt=mergeSort(nums,tmp,l,m)+mergeSort(nums,tmp,m+1,r);
        int j=m+1;
        for(int i=l;i<=m;++i){
            while(j<=r&&(long)nums[i]>2L*nums[j])++j;
            cnt+=j-(m+1);
        }
        int i=l,k=l;
        j=m+1;
        while(i<=m&&j<=r)tmp[k++]=nums[i]<=nums[j]?nums[i++]:nums[j++];
        while(i<=m)tmp[k++]=nums[i++];
        while(j<=r)tmp[k++]=nums[j++];
        System.arraycopy(tmp,l,nums,l,r-l+1);
        return cnt;
    }
}