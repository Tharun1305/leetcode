class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;
        if ((sum & 1) == 1) return false;
        int target = sum >> 1;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            if (num > target) continue;
            for (int j = target; j >= num; --j) {
                if (dp[j - num]) dp[j] = true;
            }
            if (dp[target]) return true;
        }
        return dp[target];
    }
}