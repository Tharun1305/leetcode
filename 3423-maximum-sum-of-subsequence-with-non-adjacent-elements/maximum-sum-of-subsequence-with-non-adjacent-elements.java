class Solution {
    static final int MOD=1_000_000_007;
    long[][] t;
    public int maximumSumSubsequence(int[] nums,int[][] queries) {
        int n=nums.length;
        t=new long[4*n][4];
        build(1,0,n-1,nums);
        long ans=0;
        for(int[] q:queries) {
            update(1,0,n-1,q[0],q[1]);
            ans=(ans+t[1][3])%MOD;
        }
        return (int)ans;
    }
    void build(int u,int l,int r,int[] a) {
        if(l==r) {
            t[u][3]=Math.max(0,a[l]);
            return;
        }
        int m=(l+r)>>1;
        build(u<<1,l,m,a);
        build(u<<1|1,m+1,r,a);
        merge(u);
    }
    void update(int u,int l,int r,int p,int v) {
        if(l==r) {
            t[u][3]=Math.max(0,v);
            return;
        }
        int m=(l+r)>>1;
        if(p<=m) update(u<<1,l,m,p,v);
        else update(u<<1|1,m+1,r,p,v);
        merge(u);
    }
    void merge(int u) {
        long[] a=t[u<<1],b=t[u<<1|1],c=t[u];
        c[0]=Math.max(a[0]+b[2],a[1]+b[0]);
        c[1]=Math.max(a[0]+b[3],a[1]+b[1]);
        c[2]=Math.max(a[2]+b[2],a[3]+b[0]);
        c[3]=Math.max(a[2]+b[3],a[3]+b[1]);
    }
}