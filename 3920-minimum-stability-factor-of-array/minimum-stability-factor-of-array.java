class Solution {
    public int minStable(int[] nums, int maxC) {
        int n = nums.length, c = 0;
        for (int x : nums) if (x >= 2) ++c;
        if (c <= maxC) return 0;
        int[][] st = new int[18][n];
        for (int i = 0; i < n; ++i) st[0][i] = nums[i];
        for (int j = 1; j < 18; ++j) for (int i = 0; i + (1 << j) <= n; ++i) st[j][i] = gcd(st[j - 1][i], st[j - 1][i + (1 << (j - 1))]);
        int[] lg = new int[n + 2];
        for (int i = 2; i <= n + 1; ++i) lg[i] = lg[i >> 1] + 1;
        int l = 1, r = n - 1, ans = n;
        while (l <= r) {
            int m = (l + r) >> 1;
            if (ok(st, lg, n, m, maxC)) { ans = m; r = m - 1; }
            else l = m + 1;
        }
        return ans;
    }
    private boolean ok(int[][] st, int[] lg, int n, int k, int maxC) {
        int cnt = 0, len = k + 1, j = lg[len];
        for (int i = 0; i + len <= n; ) {
            if (gcd(st[j][i], st[j][i + len - (1 << j)]) >= 2) {
                ++cnt;
                if (cnt > maxC) return false;
                i += len;
            }
            else ++i;
        }
        return true;
    }
    private int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }
}