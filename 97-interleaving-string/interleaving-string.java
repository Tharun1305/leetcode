class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        if (m + n != s3.length()) return false;
        if (n > m) {
            String tmp = s1;
            s1 = s2;
            s2 = tmp;
            int tLen = m;
            m = n;
            n = tLen;
        }
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int j = 1; j <= n; ++j) {
            dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        for (int i = 1; i <= m; ++i) {
            char c1 = s1.charAt(i - 1);
            dp[0] = dp[0] && c1 == s3.charAt(i - 1);
            for (int j = 1; j <= n; ++j) {
                char c3 = s3.charAt(i + j - 1);
                dp[j] = (dp[j] && c1 == c3) || (dp[j - 1] && s2.charAt(j - 1) == c3);
            }
        }
        return dp[n];
    }
}
