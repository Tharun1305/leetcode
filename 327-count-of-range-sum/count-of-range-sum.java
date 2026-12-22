class Solution {
    public int countRangeSum(int[] nums,int lower,int upper) {
        long[] a=new long[nums.length+1];
        for(int i=0;i<nums.length;i++) a[i+1]=a[i]+nums[i];
        return sort(a,0,a.length,lower,upper);
    }
    int sort(long[] a,int l,int r,int low,int high) {
        if(r-l<=1) return 0;
        int m=(l+r)/2,c=sort(a,l,m,low,high)+sort(a,m,r,low,high);
        int i=m,j=m,k=m,t=l;
        long[] b=new long[r-l];
        for(int x=l;x<m;x++) {
            while(i<r&&a[i]-a[x]<low) ++i;
            while(j<r&&a[j]-a[x]<=high) ++j;
            c+=j-i;
        }
        int p=l,q=m;
        while(p<m&&q<r) b[t++-l]=a[p]<=a[q]?a[p++]:a[q++];
        while(p<m) b[t++-l]=a[p++];
        while(q<r) b[t++-l]=a[q++];
        System.arraycopy(b,0,a,l,b.length);
        return c;
    }
}