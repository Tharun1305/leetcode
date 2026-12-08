class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        java.util.Arrays.sort(candidates);
        List<List<Integer>> ans = new java.util.ArrayList<>();
        backtrack(candidates, target, 0, new java.util.ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(int[] candidates, int remain, int start, List<Integer> path, List<List<Integer>> ans) {
        if (remain == 0) {
            ans.add(new java.util.ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length; ++i) {
            if (candidates[i] > remain) break;
            path.add(candidates[i]);
            backtrack(candidates, remain - candidates[i], i, path, ans);
            path.remove(path.size() - 1);
        }
    }
}