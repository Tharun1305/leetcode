class Solution {
    List<int[]>[] graph;
    int[] nums;
    int[] last;
    List<Long> costs;
    int[] ans = {0, 1};

    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = nums.length;
        this.nums = nums;
        graph = new ArrayList[n];
        last = new int[50001];
        Arrays.fill(last, -1);
        costs = new ArrayList<>();

        for(int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();

        for(int[] e : edges) {
            graph[e[0]].add(new int[]{e[1], e[2]});
            graph[e[1]].add(new int[]{e[0], e[2]});
        }

        dfs(0, 0, -1, new ArrayList<>(Arrays.asList(0, 0)));

        return ans;
    }

    private void dfs(int node, long currCost, int prev, List<Integer> left) {
        int old = last[nums[node]];
        last[nums[node]] = costs.size();
        costs.add(currCost);

        int start = left.get(0);
        long len = currCost - costs.get(start);
        int nodes = costs.size() - start;

        if(len > ans[0] || (len == ans[0] && nodes < ans[1])) {
            ans[0] = (int)len;
            ans[1] = nodes;
        }

        for(int[] e : graph[node]) {
            int next = e[0];
            if(next == prev) continue;

            List<Integer> nextLeft = new ArrayList<>(left);

            if(last[nums[next]] != -1)
                nextLeft.add(last[nums[next]] + 1);

            Collections.sort(nextLeft);
            if(nextLeft.size() > 2)
                nextLeft = new ArrayList<>(nextLeft.subList(nextLeft.size() - 2, nextLeft.size()));

            dfs(next, currCost + e[1], node, nextLeft);
        }

        last[nums[node]] = old;
        costs.remove(costs.size() - 1);
    }
}