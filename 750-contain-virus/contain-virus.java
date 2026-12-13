class Solution {
    private static final int[] DIRS = {-1, 0, 1, 0, -1};
    public int containVirus(int[][] isInfected) {
        int m = isInfected.length;
        int n = isInfected[0].length;
        int totalWalls = 0;
        while (true) {
            boolean[][] visited = new boolean[m][n];
            List<Set<Integer>> regions = new ArrayList<>();
            List<Set<Integer>> frontiers = new ArrayList<>();
            List<Integer> walls = new ArrayList<>();
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (isInfected[r][c] == 1 && !visited[r][c]) {
                        Set<Integer> region = new HashSet<>();
                        Set<Integer> frontier = new HashSet<>();
                        int[] wallCount = new int[1];
                        dfs(isInfected, visited, r, c, m, n, region, frontier, wallCount);
                        regions.add(region);
                        frontiers.add(frontier);
                        walls.add(wallCount[0]);
                    }
                }
            }
            if (regions.isEmpty()) {
                break;
            }
            int maxThreatIdx = 0;
            for (int i = 1; i < frontiers.size(); i++) {
                if (frontiers.get(i).size() > frontiers.get(maxThreatIdx).size()) {
                    maxThreatIdx = i;
                }
            }
            if (frontiers.get(maxThreatIdx).isEmpty()) {
                break;
            }
            totalWalls += walls.get(maxThreatIdx);
            for (int cell : regions.get(maxThreatIdx)) {
                isInfected[cell / n][cell % n] = -1;
            }
            for (int i = 0; i < regions.size(); i++) {
                if (i == maxThreatIdx) {
                    continue;
                }
                for (int cell : frontiers.get(i)) {
                    isInfected[cell / n][cell % n] = 1;
                }
            }
        }
        return totalWalls;
    }
    private void dfs(int[][] grid, boolean[][] visited, int r, int c, int m, int n, Set<Integer> region, Set<Integer> frontier, int[] wallCount) {
        visited[r][c] = true;
        region.add(r * n + c);
        for (int d = 0; d < 4; d++) {
            int nr = r + DIRS[d];
            int nc = c + DIRS[d + 1];
            if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                continue;
            }
            if (grid[nr][nc] == 0) {
                wallCount[0]++;
                frontier.add(nr * n + nc);
            } else if (grid[nr][nc] == 1 && !visited[nr][nc]) {
                dfs(grid, visited, nr, nc, m, n, region, frontier, wallCount);
            }
        }
    }
}