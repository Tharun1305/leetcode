class Solution {
    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private Node build(int[][] grid, int r, int c, int len) {
        if (isUniform(grid, r, c, len)) return new Node(grid[r][c] == 1, true);
        int half = len >> 1;
        Node topLeft = build(grid, r, c, half);
        Node topRight = build(grid, r, c + half, half);
        Node bottomLeft = build(grid, r + half, c, half);
        Node bottomRight = build(grid, r + half, c + half, half);
        return new Node(true, false, topLeft, topRight, bottomLeft, bottomRight);
    }

    private boolean isUniform(int[][] grid, int r, int c, int len) {
        int val = grid[r][c];
        int rEnd = r + len;
        int cEnd = c + len;
        for (int i = r; i < rEnd; ++i) {
            for (int j = c; j < cEnd; ++j) {
                if (grid[i][j] != val) return false;
            }
        }
        return true;
    }
}