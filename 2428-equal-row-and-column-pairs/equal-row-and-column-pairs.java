class Solution {
    public int equalPairs(int[][] grid){
        int n=grid.length,pairs=0;
        Map<String,Integer> rowCount=new HashMap<>();
        for(int i=0;i<n;++i){
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<n;++j){
                sb.append(grid[i][j]).append(',');
            }
            String key=sb.toString();
            rowCount.put(key,rowCount.getOrDefault(key,0)+1);
        }
        for(int j=0;j<n;++j){
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<n;++i){
                sb.append(grid[i][j]).append(',');
            }
            pairs+=rowCount.getOrDefault(sb.toString(),0);
        }
        return pairs;
    }
}