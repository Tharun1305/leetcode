class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms){
        int n=rooms.size();
        boolean[] visited=new boolean[n];
        int count=dfs(rooms,visited,0);
        return count==n;
    }
    private int dfs(List<List<Integer>> rooms,boolean[] visited,int room){
        visited[room]=true;
        int count=1;
        for(int key:rooms.get(room)){
            if(!visited[key]){
                count+=dfs(rooms,visited,key);
            }
        }
        return count;
    }
}