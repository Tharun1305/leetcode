class Solution {
    public int numWays(int steps, int arrLen) {
        int mod = 1000000007;
        int n = Math.min(steps, arrLen);
        int[] dp = new int[n];
        dp[0] = 1;

        for (int i = 1; i <= steps; ++i) {
            int[] next = new int[n];
            for (int j = 0; j < n; ++j) {
                next[j] = dp[j];
                if (j > 0) next[j] = (next[j] + dp[j - 1]) % mod;
                if (j + 1 < n) next[j] = (next[j] + dp[j + 1]) % mod;
            }
            dp = next;
        }
        return dp[0];
    }
}