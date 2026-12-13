class Solution {
    private int[][][] memo;
    private int[][] grid;
    private int n;
    public int cherryPickup(int[][] grid) {
        this.grid = grid;
        this.n = grid.length;
        this.memo = new int[n][n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    memo[i][j][k] = Integer.MIN_VALUE;
                }
            }
        }
        int ans = dp(0, 0, 0);
        return Math.max(0, ans);
    }
    private int dp(int r1, int c1, int r2) {
        int c2 = r1 + c1 - r2;
        if (r1 >= n || c1 >= n || r2 >= n || c2 < 0 || c2 >= n || grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return -1000000;
        }
        if (r1 == n - 1 && c1 == n - 1) {
            return grid[r1][c1];
        }
        if (memo[r1][c1][r2] != Integer.MIN_VALUE) {
            return memo[r1][c1][r2];
        }
        int cherries = grid[r1][c1];
        if (r1 != r2 || c1 != c2) {
            cherries += grid[r2][c2];
        }
        int best = Math.max(
            Math.max(dp(r1 + 1, c1, r2 + 1), dp(r1, c1 + 1, r2 + 1)),
            Math.max(dp(r1 + 1, c1, r2), dp(r1, c1 + 1, r2))
        );
        memo[r1][c1][r2] = cherries + best;
        return memo[r1][c1][r2];
    }
}