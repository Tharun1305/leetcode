class Solution {
    public int[] maxNumber(int[] nums1,int[] nums2,int k) {
        int m=nums1.length,n=nums2.length;
        int[] ans=new int[k];
        for(int i=Math.max(0,k-n);i<=Math.min(k,m);i++){
            int[] a=max(nums1,i),b=max(nums2,k-i);
            int[] c=merge(a,b);
            if(compare(c,0,ans,0)>0) ans=c;
        }
        return ans;
    }
    int[] max(int[] a,int k) {
        int n=a.length,d=n-k,t=0;
        int[] r=new int[k];
        for(int x:a){
            while(t>0&&d>0&&r[t-1]<x){--t;--d;}
            if(t<k) r[t++]=x;
            else --d;
        }
        return r;
    }
    int[] merge(int[] a,int[] b) {
        int[] r=new int[a.length+b.length];
        int i=0,j=0;
        for(int k=0;k<r.length;k++)
            r[k]=compare(a,i,b,j)>0?a[i++]:b[j++];
        return r;
    }
    int compare(int[] a,int i,int[] b,int j) {
        while(i<a.length&&j<b.length&&a[i]==b[j]){++i;++j;}
        if(j==b.length) return 1;
        if(i==a.length) return -1;
        return Integer.compare(a[i],b[j]);
    }
}