class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] a=new int[nums.length];
        int n=0;
        for(int x:nums) {
            int l=0,r=n;
            while(l<r) {
                int m=(l+r)/2;
                if(a[m]<x) l=m+1;
                else r=m;
            }
            a[l]=x;
            if(l==n) ++n;
        }
        return n;
    }
}