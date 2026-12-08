class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        int[] path = new int[k];
        backtrack(1, 0, n, k, path, res);
        return res;
    }

    private void backtrack(int start, int depth, int n, int k, int[] path, List<List<Integer>> res) {
        if (depth == k) {
            List<Integer> comb = new ArrayList<>(k);
            for (int i = 0; i < k; ++i) comb.add(path[i]);
            res.add(comb);
            return;
        }
        int maxStart = n - (k - depth) + 1;
        for (int num = start; num <= maxStart; ++num) {
            path[depth] = num;
            backtrack(num + 1, depth + 1, n, k, path, res);
        }
    }
}