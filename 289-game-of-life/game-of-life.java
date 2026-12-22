class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length,n=board[0].length;
        int[][] d={{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        for(int i=0;i<m;i++) for(int j=0;j<n;j++) {
            int c=0;
            for(int[] x:d) {
                int r=i+x[0],s=j+x[1];
                if(r>=0&&r<m&&s>=0&&s<n&&(board[r][s]&1)==1) ++c;
            }
            if(board[i][j]==1&&(c==2||c==3)) board[i][j]|=2;
            else if(board[i][j]==0&&c==3) board[i][j]|=2;
        }
        for(int i=0;i<m;i++) for(int j=0;j<n;j++) board[i][j]>>=1;
    }
}