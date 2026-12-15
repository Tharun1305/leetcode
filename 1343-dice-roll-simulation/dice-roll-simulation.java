class Solution {
    public int dieSimulator(int n, int[] rollMax) {
        int mod = 1000000007;
        int[][] dp = new int[6][16];

        for (int i = 0; i < 6; ++i) dp[i][1] = 1;

        for (int i = 2; i <= n; ++i) {
            int total = 0;
            int[] next = new int[6];

            for (int j = 0; j < 6; ++j) {
                for (int k = 1; k <= rollMax[j]; ++k) {
                    total = (int)((total + (long)dp[j][k]) % mod);
                    next[j] = (int)((next[j] + (long)dp[j][k]) % mod);
                }
            }

            int[][] ndp = new int[6][16];

            for (int j = 0; j < 6; ++j) {
                ndp[j][1] = (total - next[j] + mod) % mod;

                for (int k = 1; k < rollMax[j]; ++k) {
                    ndp[j][k + 1] = dp[j][k];
                }
            }

            dp = ndp;
        }

        int ans = 0;
        for (int j = 0; j < 6; ++j) {
            for (int k = 1; k <= rollMax[j]; ++k) {
                ans = (int)((ans + (long)dp[j][k]) % mod);
            }
        }

        return ans;
    }
}