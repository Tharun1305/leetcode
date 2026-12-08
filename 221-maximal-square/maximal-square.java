class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[] dp = new int[n + 1];
        int maxSide = 0, prev = 0;
        for (int i = 0; i < m; ++i) {
            prev = 0;
            for (int j = 0; j < n; ++j) {
                int temp = dp[j + 1];
                if (matrix[i][j] == '1') {
                    int minPrev = dp[j] < prev ? dp[j] : prev;
                    if (dp[j + 1] < minPrev) minPrev = dp[j + 1];
                    dp[j + 1] = minPrev + 1;
                    if (dp[j + 1] > maxSide) maxSide = dp[j + 1];
                } else {
                    dp[j + 1] = 0;
                }
                prev = temp;
            }
        }
        return maxSide * maxSide;
    }
}