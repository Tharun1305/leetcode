class Solution {
    private int timer = 0;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; ++i) adj[i] = new ArrayList<>();
        for (List<Integer> e : connections) {
            int u = e.get(0), v = e.get(1);
            adj[u].add(v);
            adj[v].add(u);
        }
        int[] tin = new int[n], low = new int[n];
        List<List<Integer>> ans = new ArrayList<>();
        dfs(0, -1, adj, tin, low, ans);
        return ans;
    }
    private void dfs(int u, int p, List<Integer>[] adj, int[] tin, int[] low, List<List<Integer>> ans) {
        tin[u] = low[u] = ++timer;
        for (int v : adj[u]) {
            if (v == p) continue;
            if (tin[v] > 0) low[u] = Math.min(low[u], tin[v]);
            else {
                dfs(v, u, adj, tin, low, ans);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > tin[u]) ans.add(Arrays.asList(u, v));
            }
        }
    }
}