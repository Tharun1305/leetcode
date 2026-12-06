class Solution {
    public int minReorder(int n,int[][] connections){
        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;++i) adj.add(new ArrayList<>());
        for(int[] edge:connections){
            adj.get(edge[0]).add(new int[]{edge[1],1});
            adj.get(edge[1]).add(new int[]{edge[0],0});
        }
        return dfs(0,-1,adj);
    }
    private int dfs(int curr,int parent,List<List<int[]>> adj){
        int changes=0;
        for(int[] next:adj.get(curr)){
            int city=next[0],cost=next[1];
            if(city!=parent){
                changes+=cost+dfs(city,curr,adj);
            }
        }
        return changes;
    }
}