class Solution {
    class BIT {
        int n;
        int[] c;
        long[] s;
        BIT(int n) {
            this.n=n;
            c=new int[n+1];
            s=new long[n+1];
        }
        void add(int i,int v,long x) {
            for(++i;i<=n;i+=i&-i) {
                c[i]+=v;
                s[i]+=x;
            }
        }
        int count(int i) {
            int r=0;
            for(;i>0;i-=i&-i) r+=c[i];
            return r;
        }
        long sum(int i) {
            long r=0;
            for(;i>0;i-=i&-i) r+=s[i];
            return r;
        }
        int kth(int k) {
            int i=0;
            for(int b=Integer.highestOneBit(n);b>0;b>>=1) {
                int j=i+b;
                if(j<=n&&c[j]<k) {
                    i=j;
                    k-=c[j];
                }
            }
            return i;
        }
        long small(int k,int[] a) {
            if(k<=0) return 0;
            int p=kth(k);
            return sum(p)+(long)(k-count(p))*a[p];
        }
        long large(int k,int[] a) {
            int t=count(n);
            if(k<=0) return 0;
            if(k>=t) return sum(n);
            return sum(n)-small(t-k,a);
        }
    }
    public long maxSum(int[] nums,int k) {
        int n=nums.length;
        int[] a=nums.clone();
        Arrays.sort(a);
        int m=0;
        for(int i=0;i<n;++i)
            if(i==0||a[i]!=a[i-1]) a[m++]=a[i];
        int[] v=Arrays.copyOf(a,m),id=new int[n];
        for(int i=0;i<n;++i) id[i]=Arrays.binarySearch(v,nums[i]);
        long ans=Long.MIN_VALUE;
        for(int l=0;l<n;++l) {
            BIT in=new BIT(m),out=new BIT(m);
            for(int i=0;i<n;++i) out.add(id[i],1,nums[i]);
            long w=0;
            for(int r=l;r<n;++r) {
                out.add(id[r],-1,-nums[r]);
                in.add(id[r],1,nums[r]);
                w+=nums[r];
                int ic=r-l+1,oc=n-ic;
                int t=Math.min(k,Math.min(ic,oc));
                if(t==0) {
                    ans=Math.max(ans,w);
                    continue;
                }
                int lo=1,hi=t,best=0;
                while(lo<=hi) {
                    int mid=(lo+hi)>>>1;
                    int x=in.kth(mid);
                    int y=out.kth(oc-mid+1);
                    if(v[x]<v[y]) {
                        best=mid;
                        lo=mid+1;
                    } else hi=mid-1;
                }
                if(best==0) ans=Math.max(ans,w);
                else ans=Math.max(ans,w+out.large(best,v)-in.small(best,v));
            }
        }
        return ans;
    }
}