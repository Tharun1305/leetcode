class Solution {
    public int strangePrinter(String s) {
        int n = s.length();
        if (n == 0) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for (int i = 1; i < n; ++i) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                sb.append(s.charAt(i));
            }
        }
        String compressed = sb.toString();
        int m = compressed.length();
        int[][] dp = new int[m][m];
        for (int i = m - 1; i >= 0; --i) {
            dp[i][i] = 1;
            for (int j = i + 1; j < m; ++j) {
                dp[i][j] = dp[i][j - 1] + 1;
                for (int k = i; k < j; ++k) {
                    if (compressed.charAt(k) == compressed.charAt(j)) {
                        int right = k + 1 <= j - 1 ? dp[k + 1][j - 1] : 0;
                        dp[i][j] = Math.min(dp[i][j], dp[i][k] + right);
                    }
                }
            }
        }
        return dp[0][m - 1];
    }
}