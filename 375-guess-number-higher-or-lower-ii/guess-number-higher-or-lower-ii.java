class Solution {
    public int getMoneyAmount(int n) {
        int[][] d=new int[n+2][n+2];
        for(int l=n;l>=1;l--)
            for(int r=l+1;r<=n;r++){
                d[l][r]=Integer.MAX_VALUE;
                for(int k=l;k<r;k++)
                    d[l][r]=Math.min(d[l][r],k+Math.max(d[l][k-1],d[k+1][r]));
            }
        return d[1][n];
    }
}