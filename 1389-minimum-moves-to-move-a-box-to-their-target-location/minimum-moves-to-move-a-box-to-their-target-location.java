class Solution {
    public int minPushBox(char[][] grid) {
        int m = grid.length, n = grid[0].length, size = m * n;
        int[] d = {-n, 1, n, -1};
        int s = 0, b = 0, t = 0;

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int p = i * n + j;
                if (grid[i][j] == 'S') s = p;
                else if (grid[i][j] == 'B') b = p;
                else if (grid[i][j] == 'T') t = p;
            }
        }

        int[] dist = new int[size * size];
        Arrays.fill(dist, Integer.MAX_VALUE);

        ArrayDeque<Integer> deque = new ArrayDeque<>();
        int start = b * size + s;
        dist[start] = 0;
        deque.offerFirst(start);

        while (!deque.isEmpty()) {
            int state = deque.pollFirst();
            int box = state / size, player = state % size;
            int cost = dist[state];

            if (box == t) return cost;

            for (int k = 0; k < 4; ++k) {
                int next = player + d[k];
                if (next < 0 || next >= size || (k == 1 && player / n != next / n) || (k == 3 && player / n != next / n)) continue;
                if (grid[next / n][next % n] == '#') continue;

                int newBox = box;
                int newPlayer = next;
                int newCost = cost;

                if (next == box) {
                    newBox = box + d[k];
                    if (newBox < 0 || newBox >= size || (k == 1 && box / n != newBox / n) || (k == 3 && box / n != newBox / n) || grid[newBox / n][newBox % n] == '#') continue;
                    newPlayer = box;
                    ++newCost;
                }

                int nextState = newBox * size + newPlayer;
                if (newCost < dist[nextState]) {
                    dist[nextState] = newCost;
                    if (newCost == cost) deque.offerFirst(nextState);
                    else deque.offerLast(nextState);
                }
            }
        }
        return -1;
    }
}