class Solution {
    public int minimumMoves(int[][] grid) {
        int n = grid.length;
        int[][][] dist = new int[n][n][2];
        for (int[][] a : dist) for (int[] b : a) Arrays.fill(b, -1);

        int[] dr = {0, 1, 0, 1};
        int[] dc = {1, 0, 0, 0};
        ArrayDeque<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{0, 0, 0});
        dist[0][0][0] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], d = cur[2];
            int moves = dist[r][c][d];

            if (r == n - 1 && c == n - 2 && d == 0) return moves;

            if (d == 0) {
                if (c + 2 < n && grid[r][c + 2] == 0 && dist[r][c + 1][0] == -1) {
                    dist[r][c + 1][0] = moves + 1;
                    q.offer(new int[]{r, c + 1, 0});
                }
                if (r + 1 < n && grid[r + 1][c] == 0 && grid[r + 1][c + 1] == 0) {
                    if (dist[r + 1][c][0] == -1) {
                        dist[r + 1][c][0] = moves + 1;
                        q.offer(new int[]{r + 1, c, 0});
                    }
                    if (dist[r][c][1] == -1) {
                        dist[r][c][1] = moves + 1;
                        q.offer(new int[]{r, c, 1});
                    }
                }
            } else {
                if (r + 2 < n && grid[r + 2][c] == 0 && dist[r + 1][c][1] == -1) {
                    dist[r + 1][c][1] = moves + 1;
                    q.offer(new int[]{r + 1, c, 1});
                }
                if (c + 1 < n && grid[r][c + 1] == 0 && grid[r + 1][c + 1] == 0) {
                    if (dist[r][c + 1][1] == -1) {
                        dist[r][c + 1][1] = moves + 1;
                        q.offer(new int[]{r, c + 1, 1});
                    }
                    if (dist[r][c][0] == -1) {
                        dist[r][c][0] = moves + 1;
                        q.offer(new int[]{r, c, 0});
                    }
                }
            }
        }
        return -1;
    }
}