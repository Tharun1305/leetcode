class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, 0, new ArrayList<>(), ans);
        return ans;
    }
    private void dfs(int[] a, int idx, List<Integer> cur, List<List<Integer>> ans) {
        ans.add(new ArrayList<>(cur));
        for (int i = idx; i < a.length; ++i) {
            if (i > idx && a[i] == a[i - 1]) continue;
            cur.add(a[i]);
            dfs(a, i + 1, cur, ans);
            cur.remove(cur.size() - 1);
        }
    }
}