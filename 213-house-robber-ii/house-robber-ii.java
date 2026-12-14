class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        return Math.max(solve(nums, 0, n - 2), solve(nums, 1, n - 1));
    }

    private int solve(int[] nums, int start, int end) {
        int prev = 0, curr = 0;

        for (int i = start; i <= end; ++i) {
            int next = Math.max(curr, prev + nums[i]);
            prev = curr;
            curr = next;
        }

        return curr;
    }
}