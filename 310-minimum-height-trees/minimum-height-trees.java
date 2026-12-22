class Solution {
    public List<Integer> findMinHeightTrees(int n,int[][] edges) {
        if(n==1) return List.of(0);
        List<Integer>[] a=new ArrayList[n];
        for(int i=0;i<n;i++) a[i]=new ArrayList<>();
        int[] d=new int[n];
        for(int[] e:edges){
            a[e[0]].add(e[1]);
            a[e[1]].add(e[0]);
            ++d[e[0]];
            ++d[e[1]];
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++) if(d[i]==1) q.offer(i);
        int r=n;
        while(r>2){
            int s=q.size();
            r-=s;
            while(s-->0){
                int x=q.poll();
                for(int y:a[x]) if(--d[y]==1) q.offer(y);
            }
        }
        return new ArrayList<>(q);
    }
}