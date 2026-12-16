class Solution {
    public int maxJumps(int[] arr, int d) {
        int n = arr.length, ans = 1;
        Integer[] idx = new Integer[n];
        int[] dp = new int[n];
        Arrays.setAll(idx, i -> i);
        Arrays.sort(idx, (a, b) -> arr[a] - arr[b]);
        Arrays.fill(dp, 1);
        for (int i : idx) {
            for (int j = i - 1; j >= Math.max(0, i - d); --j) {
                if (arr[j] >= arr[i]) break;
                dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            for (int j = i + 1; j <= Math.min(n - 1, i + d); ++j) {
                if (arr[j] >= arr[i]) break;
                dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}