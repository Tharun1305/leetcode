class Solution {
    static ArrayList<Long>[] p=new ArrayList[2];
    static {
        p[0]=new ArrayList<>();
        p[1]=new ArrayList<>();
        for(int i=1;i<=100000;++i) {
            String s=""+i;
            String r=new StringBuilder(s).reverse().toString();
            String t=new StringBuilder(s.substring(0,s.length()-1)).reverse().toString();
            long x=Long.parseLong(s+r);
            long y=Long.parseLong(s+t);
            p[(int)(x&1)].add(x);
            p[(int)(y&1)].add(y);
        }
        p[0].sort(Long::compare);
        p[1].sort(Long::compare);
    }
    public long minOperations(int[] nums) {
        long ans=0;
        for(int x:nums) {
            ArrayList<Long> a=p[x&1];
            int l=0,r=a.size();
            while(l<r) {
                int m=(l+r)>>>1;
                if(a.get(m)<x) l=m+1;
                else r=m;
            }
            long v=Long.MAX_VALUE;
            if(l<a.size()) v=a.get(l)-x;
            if(l>0) v=Math.min(v,(long)x-a.get(l-1));
            ans+=v/2;
        }
        return ans;
    }
}