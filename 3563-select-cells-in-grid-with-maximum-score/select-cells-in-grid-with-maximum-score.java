class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int n=grid.size(),mx=0;
        boolean[][] g=new boolean[101][n];
        for(int i=0;i<n;++i)
            for(int x:grid.get(i)) {
                g[x][i]=true;
                mx=Math.max(mx,x);
            }
        int[] d=new int[1<<n];
        for(int x=1;x<=mx;++x) {
            for(int j=(1<<n)-1;j>=0;--j) {
                for(int i=0;i<n;++i) {
                    if(g[x][i]&&(j&(1<<i))==0)
                        d[j|1<<i]=Math.max(d[j|1<<i],d[j]+x);
                }
            }
        }
        int ans=0;
        for(int x:d) ans=Math.max(ans,x);
        return ans;
    }
}