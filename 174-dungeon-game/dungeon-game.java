class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int m=dungeon.length,n=dungeon[0].length;
        int[][] d=new int[m+1][n+1];
        for(int[] r:d) Arrays.fill(r,Integer.MAX_VALUE);
        d[m][n-1]=d[m-1][n]=1;
        for(int i=m-1;i>=0;--i)
            for(int j=n-1;j>=0;--j)
                d[i][j]=Math.max(1,Math.min(d[i+1][j],d[i][j+1])-dungeon[i][j]);
        return d[0][0];
    }
}