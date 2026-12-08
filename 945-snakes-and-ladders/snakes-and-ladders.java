class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;
        int[] grid = new int[target + 1];
        int idx = 1;
        boolean leftToRight = true;
        for (int r = n - 1; r >= 0; --r) {
            if (leftToRight) {
                for (int c = 0; c < n; ++c) grid[idx++] = board[r][c];
            } else {
                for (int c = n - 1; c >= 0; --c) grid[idx++] = board[r][c];
            }
            leftToRight = !leftToRight;
        }
        int[] dist = new int[target + 1];
        int[] queue = new int[target + 1];
        int head = 0, tail = 0;
        dist[1] = 1;
        queue[tail++] = 1;
        while (head < tail) {
            int curr = queue[head++];
            int curDist = dist[curr];
            int maxNext = curr + 6 < target ? curr + 6 : target;
            for (int next = curr + 1; next <= maxNext; ++next) {
                int dest = grid[next] != -1 ? grid[next] : next;
                if (dest == target) return curDist;
                if (dist[dest] == 0) {
                    dist[dest] = curDist + 1;
                    queue[tail++] = dest;
                }
            }
        }
        return -1;
    }
}