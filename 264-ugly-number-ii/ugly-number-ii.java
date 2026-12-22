class Solution {
    public int nthUglyNumber(int n) {
        int[] a=new int[n];
        a[0]=1;
        int i=0,j=0,k=0;
        for(int x=1;x<n;++x){
            int p=a[i]*2,q=a[j]*3,r=a[k]*5;
            a[x]=Math.min(p,Math.min(q,r));
            if(a[x]==p) ++i;
            if(a[x]==q) ++j;
            if(a[x]==r) ++k;
        }
        return a[n-1];
    }
}