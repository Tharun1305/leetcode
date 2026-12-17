class Solution {
    public int[] numberOfPairs(int[] nums1,int[] nums2,int[][] queries) {
        int n=nums2.length,b=225,k=(n+b-1)/b;
        long[] a=new long[n],l=new long[k];
        for(int i=0;i<n;++i) a[i]=nums2[i];
        Map<Long,Integer>[] f=new HashMap[k];
        for(int i=0;i<k;++i) {
            f[i]=new HashMap<>();
            for(int j=i*b;j<Math.min(n,(i+1)*b);++j) f[i].merge(a[j],1,Integer::sum);
        }
        int[] r=new int[queries.length];
        int z=0;
        for(int[] q:queries) {
            if(q[0]==1) {
                int x=q[1],y=q[2],v=q[3];
                for(int i=x/b;i<=y/b;++i) {
                    int s=i*b,e=Math.min(n,s+b)-1;
                    if(x<=s&&e<=y) l[i]+=v;
                    else {
                        for(int j=s;j<=e;++j) a[j]+=l[i];
                        l[i]=0;
                        for(int j=Math.max(x,s);j<=Math.min(y,e);++j) a[j]+=v;
                        f[i].clear();
                        for(int j=s;j<=e;++j) f[i].merge(a[j],1,Integer::sum);
                    }
                }
            } else {
                long c=0;
                for(int x:nums1) for(int i=0;i<k;++i)
                    c+=f[i].getOrDefault((long)q[1]-x-l[i],0);
                r[z++]=(int)c;
            }
        }
        return Arrays.copyOf(r,z);
    }
}