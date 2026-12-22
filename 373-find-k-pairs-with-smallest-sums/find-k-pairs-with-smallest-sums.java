class Solution {
    public List<List<Integer>> kSmallestPairs(int[] a,int[] b,int k) {
        List<List<Integer>> r=new ArrayList<>();
        if(a.length==0||b.length==0||k==0) return r;
        PriorityQueue<int[]> q=new PriorityQueue<>((x,y)->Integer.compare(x[0],y[0]));
        for(int i=0;i<Math.min(a.length,k);i++) q.offer(new int[]{a[i]+b[0],i,0});
        while(k-->0&&!q.isEmpty()) {
            int[] x=q.poll();
            r.add(Arrays.asList(a[x[1]],b[x[2]]));
            if(x[2]+1<b.length) q.offer(new int[]{a[x[1]]+b[x[2]+1],x[1],x[2]+1});
        }
        return r;
    }
}