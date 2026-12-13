class Solution {
    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int m = n - k + 1;
        int[] windowSum = new int[m];
        int sum = 0;
        for (int i = 0; i < n; ++i) {
            sum += nums[i];
            if (i >= k) {
                sum -= nums[i - k];
            }
            if (i >= k - 1) {
                windowSum[i - k + 1] = sum;
            }
        }
        int[] left = new int[m];
        int bestLeft = 0;
        for (int i = 0; i < m; ++i) {
            if (windowSum[i] > windowSum[bestLeft]) {
                bestLeft = i;
            }
            left[i] = bestLeft;
        }
        int[] right = new int[m];
        int bestRight = m - 1;
        for (int i = m - 1; i >= 0; --i) {
            if (windowSum[i] >= windowSum[bestRight]) {
                bestRight = i;
            }
            right[i] = bestRight;
        }
        int[] ans = new int[]{-1, -1, -1};
        for (int mid = k; mid < m - k; ++mid) {
            int l = left[mid - k];
            int r = right[mid + k];
            if (ans[0] == -1 || windowSum[l] + windowSum[mid] + windowSum[r] > windowSum[ans[0]] + windowSum[ans[1]] + windowSum[ans[2]]) {
                ans[0] = l;
                ans[1] = mid;
                ans[2] = r;
            }
        }
        return ans;
    }
}