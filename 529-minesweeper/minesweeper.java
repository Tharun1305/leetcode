class Solution {
    public char[][] updateBoard(char[][] board,int[] click) {
        int r=click[0],c=click[1];
        if(board[r][c]=='M'){board[r][c]='X';return board;}
        dfs(board,r,c);
        return board;
    }
    void dfs(char[][] b,int r,int c){
        int m=b.length,n=b[0].length;
        if(r<0||r>=m||c<0||c>=n||b[r][c]!='E')return;
        int mines=0;
        for(int dr=-1;dr<=1;++dr)for(int dc=-1;dc<=1;++dc){
            int nr=r+dr,nc=c+dc;
            if(nr>=0&&nr<m&&nc>=0&&nc<n&&b[nr][nc]=='M')++mines;
        }
        if(mines>0){b[r][c]=(char)('0'+mines);return;}
        b[r][c]='B';
        for(int dr=-1;dr<=1;++dr)for(int dc=-1;dc<=1;++dc)dfs(b,r+dr,c+dc);
    }
}