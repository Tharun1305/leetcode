class Solution {
    public double frogPosition(int n, int[][] edges, int t, int target) {
        List<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; ++i) graph[i] = new ArrayList<>();
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        return dfs(1, 0, t, target, 1.0, graph);
    }

    private double dfs(int node, int parent, int t, int target, double prob, List<Integer>[] graph) {
        int children = graph[node].size() - (parent == 0 ? 0 : 1);
        if (node == target) return t == 0 || children == 0 ? prob : 0.0;
        if (t == 0 || children == 0) return 0.0;
        for (int next : graph[node]) {
            if (next != parent) {
                double ans = dfs(next, node, t - 1, target, prob / children, graph);
                if (ans > 0) return ans;
            }
        }
        return 0.0;
    }
}