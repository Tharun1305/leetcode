class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3];

        for (int i = 0; i < n; ++i) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }

        Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));

        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; --i) {
            int low = i + 1, high = n;

            while (low < high) {
                int mid = low + (high - low) / 2;
                if (jobs[mid][0] < jobs[i][1]) low = mid + 1;
                else high = mid;
            }

            dp[i] = Math.max(dp[i + 1], jobs[i][2] + dp[low]);
        }

        return dp[0];
    }
}