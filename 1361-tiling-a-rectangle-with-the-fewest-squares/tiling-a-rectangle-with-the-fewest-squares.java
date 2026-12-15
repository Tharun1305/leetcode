class Solution {
    int ans = Integer.MAX_VALUE;
    int[] height;

    public int tilingRectangle(int n, int m) {
        height = new int[m];
        dfs(n, m, 0);
        return ans;
    }

    private void dfs(int n, int m, int count) {
        if (count >= ans) return;

        int min = n, pos = -1;

        for (int i = 0; i < m; ++i) {
            if (height[i] < min) {
                min = height[i];
                pos = i;
            }
        }

        if (pos == -1) {
            ans = count;
            return;
        }

        int end = pos;
        while (end < m && height[end] == min) ++end;

        for (int len = Math.min(end - pos, n - min); len >= 1; --len) {
            for (int i = pos; i < pos + len; ++i) height[i] += len;
            dfs(n, m, count + 1);
            for (int i = pos; i < pos + len; ++i) height[i] -= len;
        }
    }
}