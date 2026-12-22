class Solution {
    public String getPermutation(int n,int k) {
        List<Integer> l=new ArrayList<>();
        int[] f=new int[n+1];
        f[0]=1;
        for(int i=1;i<=n;++i) {
            f[i]=f[i-1]*i;
            l.add(i);
        }
        StringBuilder s=new StringBuilder();
        --k;
        for(int i=n;i>0;--i) {
            int x=k/f[i-1];
            s.append(l.remove(x));
            k%=f[i-1];
        }
        return s.toString();
    }
}