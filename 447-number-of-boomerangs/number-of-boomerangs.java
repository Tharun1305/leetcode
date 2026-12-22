class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int n=points.length,ans=0;
        Map<Integer,Integer> map=new HashMap<>(n);
        for(int i=0;i<n;++i){
            map.clear();
            int x1=points[i][0],y1=points[i][1];
            for(int j=0;j<n;++j){
                if(i==j)continue;
                int dx=x1-points[j][0],dy=y1-points[j][1],d=dx*dx+dy*dy,c=map.getOrDefault(d,0);
                ans+=c<<1;
                map.put(d,c+1);
            }
        }
        return ans;
    }
}