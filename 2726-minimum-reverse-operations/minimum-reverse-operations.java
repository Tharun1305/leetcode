class Solution {
    public int[] minReverseOperations(int n,int p,int[] banned,int k) {
        int[] d=new int[n],q=new int[n];
        Arrays.fill(d,-1);
        boolean[] ban=new boolean[n];
        for(int x:banned) ban[x]=true;
        TreeSet<Integer>[] s=new TreeSet[2];
        s[0]=new TreeSet<>();
        s[1]=new TreeSet<>();
        for(int i=0;i<n;++i)
            if(!ban[i]&&i!=p) s[i&1].add(i);
        int h=0,t=0;
        q[t++]=p;
        d[p]=0;
        while(h<t) {
            int x=q[h++];
            int l=Math.max(0,Math.max(x-k+1,k-1-x));
            int r=Math.min(n-1,Math.min(x+k-1,2*n-k-x-1));
            TreeSet<Integer> a=s[(x+k-1)&1];
            Integer y=a.ceiling(l);
            while(y!=null&&y<=r) {
                d[y]=d[x]+1;
                q[t++]=y;
                a.remove(y);
                y=a.ceiling(l);
            }
        }
        return d;
    }
}