class Solution {
    public int nextGreaterElement(int n) {
        char[] a=String.valueOf(n).toCharArray();
        int m=a.length,i=m-2;
        while(i>=0&&a[i]>=a[i+1])--i;
        if(i<0)return -1;
        int j=m-1;
        while(a[j]<=a[i])--j;
        char t=a[i];a[i]=a[j];a[j]=t;
        for(int l=i+1,r=m-1;l<r;++l,--r){t=a[l];a[l]=a[r];a[r]=t;}
        long ans=Long.parseLong(new String(a));
        return ans>Integer.MAX_VALUE?-1:(int)ans;
    }
}