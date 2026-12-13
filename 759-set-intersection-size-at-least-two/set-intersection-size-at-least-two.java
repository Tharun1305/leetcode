class Solution {
    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] != b[1] ? a[1] - b[1] : b[0] - a[0]);
        int p1 = -1;
        int p2 = -1;
        int ans = 0;
        for (int[] iv : intervals) {
            int start = iv[0];
            int end = iv[1];
            if (start <= p1) {
                continue;
            }
            if (start > p2) {
                ans += 2;
                p1 = end - 1;
                p2 = end;
            } else {
                ans += 1;
                p1 = p2;
                p2 = end;
            }
        }
        return ans;
    }
}