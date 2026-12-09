class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int max = 0;
        for (int x : nums) if (x > max) max = x;

        int[] freq = new int[max + 1];
        for (int x : nums) freq[x]++;

        long[] cnt = new long[max + 1];
        for (int g = max; g >= 1; g--) {
            long mult = 0, higher = 0;
            for (int m = g; m <= max; m += g) {
                mult += freq[m];
                higher += cnt[m];
            }
            cnt[g] = mult * (mult - 1) / 2 - higher;
        }

        for (int i = 1; i <= max; i++) cnt[i] += cnt[i - 1];

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            long q = queries[i];
            int lo = 1, hi = max;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (cnt[mid] <= q) lo = mid + 1;
                else hi = mid;
            }
            ans[i] = lo;
        }
        return ans;
    }
}