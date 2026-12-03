class Solution {
    long[] pre,val;
    int[] cnt,dq;
    int n,l,r;
    public long maximumSum(int[] nums,int m,int l,int r) {
        n=nums.length;
        this.l=l;
        this.r=r;
        pre=new long[n+1];
        for(int i=0;i<n;++i) pre[i+1]=pre[i]+nums[i];
        val=new long[n+1];
        cnt=new int[n+1];
        dq=new int[n+2];
        long lo=0,hi=20000000000L,ans=hi;
        solve(0);
        if(cnt[n]<=m) return val[n];
        while(lo<=hi) {
            long mid=lo+(hi-lo)/2;
            solve(mid);
            if(cnt[n]<=m) {
                ans=mid;
                hi=mid-1;
            } else lo=mid+1;
        }
        solve(ans);
        return val[n]+ans*m;
    }
    void solve(long x) {
        val[0]=Long.MIN_VALUE/4;
        cnt[0]=0;
        int h=0,t=0;
        for(int i=1;i<=n;++i) {
            int j=i-l;
            if(j>=0) {
                long key=nv(j)-pre[j];
                int c=nc(j);
                while(t>h) {
                    int z=dq[t-1];
                    long v=nv(z)-pre[z];
                    if(v<key||v==key&&nc(z)>=c) --t;
                    else break;
                }
                dq[t++]=j;
            }
            while(t>h&&dq[h]<i-r) ++h;
            long v=val[i-1];
            int c=cnt[i-1];
            if(t>h) {
                int z=dq[h];
                long w=nv(z)-pre[z]+pre[i]-x;
                int q=nc(z)+1;
                if(w>v||w==v&&q<c) {
                    v=w;
                    c=q;
                }
            }
            val[i]=v;
            cnt[i]=c;
        }
    }
    long nv(int i) {
        return Math.max(0,val[i]);
    }
    int nc(int i) {
        return val[i]>0?cnt[i]:0;
    }
}