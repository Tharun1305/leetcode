
class Solution {
    class Cell {
        int row,col,height;
        Cell(int row,int col,int height) {
            this.row=row;
            this.col=col;
            this.height=height;
        }
    }

    public int trapRainWater(int[][] heights) {
        if(heights==null||heights.length==0||heights[0].length==0) return 0;
        int m=heights.length,n=heights[0].length,res=0;
        boolean[][] vis=new boolean[m][n];
        PriorityQueue<Cell> pq=new PriorityQueue<>((a,b)->Integer.compare(a.height,b.height));
        for(int i=0;i<m;++i) {
            vis[i][0]=vis[i][n-1]=true;
            pq.offer(new Cell(i,0,heights[i][0]));
            if(n>1) pq.offer(new Cell(i,n-1,heights[i][n-1]));
        }
        for(int j=0;j<n;++j) {
            if(!vis[0][j]) {
                vis[0][j]=true;
                pq.offer(new Cell(0,j,heights[0][j]));
            }
            if(!vis[m-1][j]) {
                vis[m-1][j]=true;
                pq.offer(new Cell(m-1,j,heights[m-1][j]));
            }
        }
        int[][] dirs={{-1,0},{1,0},{0,-1},{0,1}};
        while(!pq.isEmpty()) {
            Cell c=pq.poll();
            for(int[] d:dirs) {
                int r=c.row+d[0],col=c.col+d[1];
                if(r>=0&&r<m&&col>=0&&col<n&&!vis[r][col]) {
                    vis[r][col]=true;
                    res+=Math.max(0,c.height-heights[r][col]);
                    pq.offer(new Cell(r,col,Math.max(c.height,heights[r][col])));
                }
            }
        }
        return res;
    }
}
