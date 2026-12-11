class Solution {
    public int findRotateSteps(String ring, String key) {
        int n = ring.length();
        int m = key.length();
        List<Integer>[] pos = new ArrayList[26];
        for (int i = 0; i < 26; ++i) {
            pos[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; ++i) {
            pos[ring.charAt(i) - 'a'].add(i);
        }
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        for (int p : pos[key.charAt(0) - 'a']) {
            dp[0][p] = Math.min(p, n - p) + 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int cur : pos[key.charAt(i) - 'a']) {
                for (int prev : pos[key.charAt(i - 1) - 'a']) {
                    int diff = Math.abs(cur - prev);
                    int step = Math.min(diff, n - diff);
                    dp[i][cur] = Math.min(dp[i][cur], dp[i - 1][prev] + step + 1);
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int p : pos[key.charAt(m - 1) - 'a']) {
            ans = Math.min(ans, dp[m - 1][p]);
        }
        return ans;
    }
}