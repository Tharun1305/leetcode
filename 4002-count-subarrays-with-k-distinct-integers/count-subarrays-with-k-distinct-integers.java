class Solution {
    public long countSubarrays(int[] nums, int k, int m) {
        int[] f1 = new int[100001], f2 = new int[100001];
        int d = 0, v = 0, l = 0, p = 0;
        long ans = 0;
        for (int r = 0; r < nums.length; ++r) {
            int x = nums[r];
            if (++f1[x] == 1) ++d;
            if (f1[x] == m) ++v;
            ++f2[x];
            while (d > k) {
                int y = nums[l++];
                if (f1[y] == m) --v;
                if (--f1[y] == 0) --d;
            }
            while (p < l) --f2[nums[p++]];
            if (d == k && v == k) {
                while (f2[nums[p]] > m) --f2[nums[p++]];
                ans += p - l + 1;
            }
        }
        return ans;
    }
}