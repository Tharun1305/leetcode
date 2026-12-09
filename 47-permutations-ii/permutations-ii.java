class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, new boolean[nums.length], new ArrayList<>(), ans);
        return ans;
    }
    private void dfs(int[] a, boolean[] vis, List<Integer> cur, List<List<Integer>> ans) {
        if (cur.size() == a.length) { ans.add(new ArrayList<>(cur)); return; }
        for (int i = 0; i < a.length; ++i) {
            if (vis[i] || (i > 0 && a[i] == a[i - 1] && !vis[i - 1])) continue;
            vis[i] = true;
            cur.add(a[i]);
            dfs(a, vis, cur, ans);
            cur.remove(cur.size() - 1);
            vis[i] = false;
        }
    }
}