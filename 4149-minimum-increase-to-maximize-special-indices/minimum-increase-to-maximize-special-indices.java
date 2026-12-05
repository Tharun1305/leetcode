class Solution {
    public long minIncrease(int[] arr) {
        int m = arr.length;
        long[] costArr = new long[m];

        for(int j = 1; j < m - 1; j++) {
            int temp = Math.max(arr[j - 1], arr[j + 1]) + 1;
            costArr[j] = Math.max(0, temp - arr[j]);
        }

        long[][] dp = new long[m][2];
        int[][] count = new int[m][2];

        for(int j = 1; j < m - 1; j++) {
            if(count[j - 1][0] > count[j - 1][1] ||
               (count[j - 1][0] == count[j - 1][1] && dp[j - 1][0] <= dp[j - 1][1])) {
                dp[j][0] = dp[j - 1][0];
                count[j][0] = count[j - 1][0];
            }else {
                dp[j][0] = dp[j - 1][1];
                count[j][0] = count[j - 1][1];
            }

            dp[j][1] = dp[j - 1][0] + costArr[j];
            count[j][1] = count[j - 1][0] + 1;
        }

        if(count[m - 2][0] > count[m - 2][1] ||
           (count[m - 2][0] == count[m - 2][1] && dp[m - 2][0] <= dp[m - 2][1]))
            return dp[m - 2][0];

        return dp[m - 2][1];
    }
}