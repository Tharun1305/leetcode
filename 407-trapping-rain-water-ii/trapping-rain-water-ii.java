class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m=heightMap.length,n=heightMap[0].length;
        if(m<3||n<3) return 0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);
        boolean[][] vis=new boolean[m][n];
        for(int i=0;i<m;++i){
            pq.offer(new int[]{i,0,heightMap[i][0]});
            pq.offer(new int[]{i,n-1,heightMap[i][n-1]});
            vis[i][0]=vis[i][n-1]=true;
        }
        for(int j=1;j<n-1;++j){
            pq.offer(new int[]{0,j,heightMap[0][j]});
            pq.offer(new int[]{m-1,j,heightMap[m-1][j]});
            vis[0][j]=vis[m-1][j]=true;
        }
        int[][] dirs={{1,0},{-1,0},{0,1},{0,-1}};
        int water=0;
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            for(int[] d:dirs){
                int r=cur[0]+d[0],c=cur[1]+d[1];
                if(r>=0&&r<m&&c>=0&&c<n&&!vis[r][c]){
                    vis[r][c]=true;
                    if(heightMap[r][c]<cur[2]) water+=cur[2]-heightMap[r][c];
                    pq.offer(new int[]{r,c,Math.max(heightMap[r][c],cur[2])});
                }
            }
        }
        return water;
    }
}