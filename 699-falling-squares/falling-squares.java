class Solution {
    public List<Integer> fallingSquares(int[][] positions) {
        List<int[]> intervals = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int maxHeight = 0;
        for (int[] pos : positions) {
            int left = pos[0];
            int side = pos[1];
            int right = left + side;
            int baseHeight = 0;
            for (int[] interval : intervals) {
                if (interval[0] < right && interval[1] > left) {
                    baseHeight = Math.max(baseHeight, interval[2]);
                }
            }
            int currentHeight = baseHeight + side;
            intervals.add(new int[]{left, right, currentHeight});
            maxHeight = Math.max(maxHeight, currentHeight);
            ans.add(maxHeight);
        }
        return ans;
    }
}
