class Solution {
    public int checkRecord(int n) {
        int MOD = 1000000007;
        long[][] dp = new long[2][3];
        dp[0][0] = 1;
        for (int i = 0; i < n; ++i) {
            long[][] next = new long[2][3];
            for (int a = 0; a < 2; ++a) {
                for (int l = 0; l < 3; ++l) {
                    long val = dp[a][l];
                    if (val == 0) {
                        continue;
                    }
                    next[a][0] = (next[a][0] + val) % MOD;
                    if (a + 1 < 2) {
                        next[a + 1][0] = (next[a + 1][0] + val) % MOD;
                    }
                    if (l + 1 < 3) {
                        next[a][l + 1] = (next[a][l + 1] + val) % MOD;
                    }
                }
            }
            dp = next;
        }
        long ans = 0;
        for (int a = 0; a < 2; ++a) {
            for (int l = 0; l < 3; ++l) {
                ans = (ans + dp[a][l]) % MOD;
            }
        }
        return (int) ans;
    }
}