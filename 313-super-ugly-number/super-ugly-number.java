class Solution {
    public int nthSuperUglyNumber(int n,int[] primes) {
        int k=primes.length;
        int[] p=new int[k];
        long[] a=new long[n];
        a[0]=1;
        for(int i=1;i<n;i++){
            long x=Long.MAX_VALUE;
            for(int j=0;j<k;j++) x=Math.min(x,(long)primes[j]*a[p[j]]);
            a[i]=x;
            for(int j=0;j<k;j++)
                if((long)primes[j]*a[p[j]]==x) ++p[j];
        }
        return (int)a[n-1];
    }
}