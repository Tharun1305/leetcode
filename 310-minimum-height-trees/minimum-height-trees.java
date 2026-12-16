class Solution {
    public List<Integer> findMinHeightTrees(int n,int[][] edges) {
        if(n==1) return List.of(0);
        List<Integer>[] g=new ArrayList[n];
        int[] d=new int[n];
        for(int i=0;i<n;++i) g[i]=new ArrayList<>();
        for(int[] e:edges) {
            g[e[0]].add(e[1]);
            g[e[1]].add(e[0]);
            ++d[e[0]];
            ++d[e[1]];
        }
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;++i) if(d[i]==1) q.offer(i);
        int left=n;
        while(left>2) {
            int sz=q.size();
            left-=sz;
            while(sz-->0) {
                int u=q.poll();
                for(int v:g[u]) if(--d[v]==1) q.offer(v);
            }
        }
        return new ArrayList<>(q);
    }
}