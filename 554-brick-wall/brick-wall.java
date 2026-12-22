class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        java.util.HashMap<Long,Integer> gap=new java.util.HashMap<>();
        int max=0,n=wall.size();
        for(List<Integer> row:wall){
            long pos=0;
            int sz=row.size()-1;
            for(int i=0;i<sz;++i){
                pos+=row.get(i);
                int c=gap.getOrDefault(pos,0)+1;
                gap.put(pos,c);
                if(c>max)max=c;
            }
        }
        return n-max;
    }
}