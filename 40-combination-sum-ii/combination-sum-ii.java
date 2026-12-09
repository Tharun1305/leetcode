class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }
    private void dfs(int[] a, int t, int idx, List<Integer> cur, List<List<Integer>> ans) {
        if (t == 0) { ans.add(new ArrayList<>(cur)); return; }
        for (int i = idx; i < a.length; ++i) {
            if (i > idx && a[i] == a[i - 1]) continue;
            if (a[i] > t) break;
            cur.add(a[i]);
            dfs(a, t - a[i], i + 1, cur, ans);
            cur.remove(cur.size() - 1);
        }
    }
}