class Solution {
    int m,n;
    int[][] h;
    int[] dirs={1,0,-1,0,1};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        h=heights;
        m=h.length;
        n=h[0].length;
        boolean[][] pac=new boolean[m][n],atl=new boolean[m][n];
        for(int i=0;i<m;++i){dfs(i,0,pac);dfs(i,n-1,atl);}
        for(int j=0;j<n;++j){dfs(0,j,pac);dfs(m-1,j,atl);}
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<m;++i){for(int j=0;j<n;++j){if(pac[i][j]&&atl[i][j])res.add(Arrays.asList(i,j));}}
        return res;
    }
    void dfs(int r,int c,boolean[][] vis){
        vis[r][c]=true;
        for(int d=0;d<4;++d){int nr=r+dirs[d],nc=c+dirs[d+1];if(nr>=0&&nr<m&&nc>=0&&nc<n&&!vis[nr][nc]&&h[nr][nc]>=h[r][c])dfs(nr,nc,vis);}
    }
}