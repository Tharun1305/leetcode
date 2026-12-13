class Solution {
    private static final int[][] MOVES = {
        {1, 3},
        {0, 2, 4},
        {1, 5},
        {0, 4},
        {1, 3, 5},
        {2, 4}
    };
    private static final int[] POW10 = {100000, 10000, 1000, 100, 10, 1};
    public int slidingPuzzle(int[][] board) {
        int target = 123450;
        int start = 0;
        int zeroIdx = 0;
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 3; c++) {
                int idx = r * 3 + c;
                int val = board[r][c];
                start = start * 10 + val;
                if (val == 0) {
                    zeroIdx = idx;
                }
            }
        }
        if (start == target) {
            return 0;
        }
        boolean[] visited = new boolean[1000000];
        int[] queueState = new int[720];
        int[] queueZero = new int[720];
        int head = 0;
        int tail = 0;
        visited[start] = true;
        queueState[tail] = start;
        queueZero[tail] = zeroIdx;
        tail++;
        int steps = 0;
        while (head < tail) {
            int levelSize = tail - head;
            steps++;
            for (int k = 0; k < levelSize; k++) {
                int state = queueState[head];
                int zPos = queueZero[head];
                head++;
                int[] nextPositions = MOVES[zPos];
                for (int m = 0; m < nextPositions.length; m++) {
                    int nPos = nextPositions[m];
                    int nextState = swapDigits(state, zPos, nPos);
                    if (nextState == target) {
                        return steps;
                    }
                    if (!visited[nextState]) {
                        visited[nextState] = true;
                        queueState[tail] = nextState;
                        queueZero[tail] = nPos;
                        tail++;
                    }
                }
            }
        }
        return -1;
    }
    private int swapDigits(int state, int i, int j) {
        int digitI = (state / POW10[i]) % 10;
        int digitJ = (state / POW10[j]) % 10;
        return state - digitI * POW10[i] - digitJ * POW10[j] + digitI * POW10[j] + digitJ * POW10[i];
    }
}