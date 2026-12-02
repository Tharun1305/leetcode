class Solution {
    public List<List<Integer>> getSkyline(int[][] b) {
        List<int[]> e=new ArrayList<>();
        for(int[] x:b) {
            e.add(new int[]{x[0],-x[2]});
            e.add(new int[]{x[1],x[2]});
        }
        Collections.sort(e,(a,c)->a[0]!=c[0]?a[0]-c[0]:a[1]-c[1]);
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        q.add(0);
        List<List<Integer>> r=new ArrayList<>();
        int prev=0;
        for(int[] x:e) {
            if(x[1]<0) q.add(-x[1]);
            else q.remove(x[1]);
            int h=q.peek();
            if(h!=prev) {
                r.add(Arrays.asList(x[0],h));
                prev=h;
            }
        }
        return r;
    }
}