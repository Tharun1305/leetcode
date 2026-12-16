class Solution {
    public int minJumps(int[] arr) {
        int n = arr.length;
        if (n == 1) return 0;
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; ++i) map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        visited[0] = true;
        int steps = 0;
        while (!q.isEmpty()) {
            for (int size = q.size(); size > 0; --size) {
                int i = q.poll();
                if (i == n - 1) return steps;
                if (i > 0 && !visited[i - 1]) { visited[i - 1] = true; q.offer(i - 1); }
                if (i + 1 < n && !visited[i + 1]) { visited[i + 1] = true; q.offer(i + 1); }
                List<Integer> list = map.remove(arr[i]);
                if (list != null) for (int j : list) if (!visited[j]) { visited[j] = true; q.offer(j); }
            }
            ++steps;
        }
        return -1;
    }
}