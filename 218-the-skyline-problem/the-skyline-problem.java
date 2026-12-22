class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> a=new ArrayList<>();
        for(int[] b:buildings){
            a.add(new int[]{b[0],-b[2]});
            a.add(new int[]{b[1],b[2]});
        }
        Collections.sort(a,(x,y)->x[0]!=y[0]?x[0]-y[0]:x[1]-y[1]);
        TreeMap<Integer,Integer> m=new TreeMap<>();
        m.put(0,1);
        List<List<Integer>> ans=new ArrayList<>();
        int prev=0;
        for(int[] p:a){
            if(p[1]<0) m.put(-p[1],m.getOrDefault(-p[1],0)+1);
            else{
                int c=m.get(p[1]);
                if(c==1) m.remove(p[1]);
                else m.put(p[1],c-1);
            }
            int h=m.lastKey();
            if(h!=prev){
                ans.add(Arrays.asList(p[0],h));
                prev=h;
            }
        }
        return ans;
    }
}