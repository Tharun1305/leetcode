class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        if (min == max) return 0;
        int size = Math.max(1, (max - min + n - 2) / (n - 1));
        int count = (max - min) / size + 1;
        int[] low = new int[count], high = new int[count];
        boolean[] used = new boolean[count];
        for (int x : nums) {
            int idx = (x - min) / size;
            low[idx] = used[idx] ? Math.min(low[idx], x) : x;
            high[idx] = used[idx] ? Math.max(high[idx], x) : x;
            used[idx] = true;
        }
        int ans = 0, prev = min;
        for (int i = 0; i < count; ++i) {
            if (used[i]) {
                ans = Math.max(ans, low[i] - prev);
                prev = high[i];
            }
        }
        return ans;
    }
}