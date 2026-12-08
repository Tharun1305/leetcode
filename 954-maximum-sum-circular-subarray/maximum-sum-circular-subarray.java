class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        int curMax = 0, maxSum = nums[0];
        int curMin = 0, minSum = nums[0];
        for (int i = 0, n = nums.length; i < n; ++i) {
            int x = nums[i];
            total += x;
            curMax = curMax > 0 ? curMax + x : x;
            if (curMax > maxSum) maxSum = curMax;
            curMin = curMin < 0 ? curMin + x : x;
            if (curMin < minSum) minSum = curMin;
        }
        return maxSum < 0 ? maxSum : (maxSum > total - minSum ? maxSum : total - minSum);
    }
}