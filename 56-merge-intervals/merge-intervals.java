class Solution {
    public int[][] merge(int[][] intervals) {
        java.util.Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        java.util.List<int[]> merged = new java.util.ArrayList<>();
        for (int[] curr : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < curr[0]) {
                merged.add(curr);
            } else {
                int[] last = merged.get(merged.size() - 1);
                if (curr[1] > last[1]) last[1] = curr[1];
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}