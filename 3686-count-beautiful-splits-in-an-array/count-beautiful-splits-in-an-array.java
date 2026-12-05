class Solution {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        if(n < 3) return 0;

        long b = 31, MOD = 1000000007;
        long[] h = new long[n + 1], p = new long[n + 1];
        p[0] = 1;

        for(int i = 0; i < n; i++) {
            h[i + 1] = (h[i] * b + nums[i]) % MOD;
            p[i + 1] = p[i] * b % MOD;
        }

        int cnt = 0;

        for(int i = 1; i < n - 1; i++) {
            for(int j = i + 1; j < n; j++) {
                if(isSameHash(h, p, MOD, 0, i, i, j) ||
                   isSameHash(h, p, MOD, i, j, j, n))
                    cnt++;
            }
        }

        return cnt;
    }

    private boolean isSameHash(long[] h, long[] p, long MOD, int s1, int e1, int s2, int e2) {
        int len = e1 - s1;
        if(len > e2 - s2) return false;

        long h1 = (h[e1] - h[s1] * p[len] % MOD + MOD) % MOD;
        long h2 = (h[s2 + len] - h[s2] * p[len] % MOD + MOD) % MOD;

        return h1 == h2;
    }
}