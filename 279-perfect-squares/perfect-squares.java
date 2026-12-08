class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        java.util.Arrays.fill(dp, n);
        dp[0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j * j <= i; ++j) {
                int sq = j * j;
                if (dp[i - sq] + 1 < dp[i]) dp[i] = dp[i - sq] + 1;
            }
        }
        return dp[n];
    }
}