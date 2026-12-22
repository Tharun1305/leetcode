class Solution {
    public int maxEnvelopes(int[][] e) {
        Arrays.sort(e,(a,b)->a[0]==b[0]?b[1]-a[1]:a[0]-b[0]);
        int[] a=new int[e.length];
        int n=0;
        for(int[] x:e) {
            int l=0,r=n;
            while(l<r) {
                int m=(l+r)/2;
                if(a[m]<x[1]) l=m+1;
                else r=m;
            }
            a[l]=x[1];
            if(l==n) ++n;
        }
        return n;
    }
}