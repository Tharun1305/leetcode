class Solution {
    public long maximumScore(int[] nums,int k) {
        long ans=0,neg=Long.MIN_VALUE/4;
        int n=nums.length,m=2*k;
        for(int s=0;s<3;++s) {
            long[][] d=new long[m+1][3];
            for(long[] a:d) Arrays.fill(a,neg);
            d[0][s]=0;
            for(int x:nums) {
                for(int j=m-1;j>=0;--j) {
                    for(int b=0;b<3;++b) {
                        if(d[j][b]==neg) continue;
                        if(b<2)
                            d[j+1][b+1]=Math.max(d[j+1][b+1],d[j][b]+x);
                        if(b>0)
                            d[j+1][b-1]=Math.max(d[j+1][b-1],d[j][b]-x);
                    }
                }
            }
            for(int j=0;j<=m;j+=2)
                ans=Math.max(ans,d[j][s]);
        }
        return ans;
    }
}