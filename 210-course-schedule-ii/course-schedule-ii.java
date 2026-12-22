class Solution {
    public int[] findOrder(int numCourses,int[][] prerequisites) {
        List<Integer>[] g=new ArrayList[numCourses];
        for(int i=0;i<numCourses;++i) g[i]=new ArrayList<>();
        int[] d=new int[numCourses];
        for(int[] p:prerequisites) {
            g[p[1]].add(p[0]);
            ++d[p[0]];
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;++i)
            if(d[i]==0) q.offer(i);
        int[] a=new int[numCourses];
        int k=0;
        while(!q.isEmpty()) {
            int u=q.poll();
            a[k++]=u;
            for(int v:g[u])
                if(--d[v]==0) q.offer(v);
        }
        return k==numCourses?a:new int[0];
    }
}