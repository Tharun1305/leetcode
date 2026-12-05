class Solution {
    public int minimumCost(String target, String[] words, int[] costs) {
        int n = target.length(), mod1 = 1000000007, mod2 = 1000000009, base = 31;
        HashMap<Long, Integer>[] map = new HashMap[n + 1];
        boolean[] seen = new boolean[n + 1];
        int[] lens = new int[316];
        int k = 0;

        for (int i = 0; i < words.length; i++) {
            int len = words[i].length();
            if (map[len] == null) {
                map[len] = new HashMap<>();
                lens[k++] = len;
            }

            long a = 0, b = 0;
            for (int j = 0; j < len; j++) {
                int v = words[i].charAt(j) - 'a' + 1;
                a = (a * base + v) % mod1;
                b = (b * base + v) % mod2;
            }

            long h = a * mod2 + b;
            map[len].merge(h, costs[i], Math::min);
        }

        long[] h1 = new long[n + 1], h2 = new long[n + 1];
        long[] p1 = new long[n + 1], p2 = new long[n + 1];
        p1[0] = p2[0] = 1;

        for (int i = 0; i < n; i++) {
            int v = target.charAt(i) - 'a' + 1;
            h1[i + 1] = (h1[i] * base + v) % mod1;
            h2[i + 1] = (h2[i] * base + v) % mod2;
            p1[i + 1] = p1[i] * base % mod1;
            p2[i + 1] = p2[i] * base % mod2;
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] == Integer.MAX_VALUE) continue;

            for (int x = 0; x < k; x++) {
                int len = lens[x];
                if (i + len > n) continue;

                long a = (h1[i + len] - h1[i] * p1[len] % mod1 + mod1) % mod1;
                long b = (h2[i + len] - h2[i] * p2[len] % mod2 + mod2) % mod2;
                Integer c = map[len].get(a * mod2 + b);

                if (c != null)
                    dp[i + len] = Math.min(dp[i + len], dp[i] + c);
            }
        }

        return dp[n] == Integer.MAX_VALUE ? -1 : dp[n];
    }
}