class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length, n = seats[0].length, size = 1 << n;
        int[] dp = new int[size];
        for (int i = 0; i < m; ++i) {
            int[] next = new int[size];
            for (int mask = 0; mask < size; ++mask) {
                if ((mask & (mask << 1)) != 0) continue;
                boolean valid = true;
                int count = Integer.bitCount(mask);
                for (int j = 0; j < n; ++j) {
                    if ((mask & (1 << j)) != 0 && seats[i][j] == '#') {
                        valid = false;
                        break;
                    }
                }
                if (!valid) continue;
                for (int prev = 0; prev < size; ++prev) {
                    if ((prev & (mask << 1)) == 0 && (prev & (mask >> 1)) == 0) next[mask] = Math.max(next[mask], dp[prev] + count);
                }
            }
            dp = next;
        }
        int ans = 0;
        for (int x : dp) ans = Math.max(ans, x);
        return ans;
    }
}