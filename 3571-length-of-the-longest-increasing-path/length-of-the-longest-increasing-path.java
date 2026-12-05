class Solution {
    private int lis(List<int[]> arr) {
        arr.sort((a, b) -> {
            if(a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(b[1], a[1]);
        });

        int[] res = new int[arr.size()];
        int len = 0;

        for(int[] p : arr) {
            int y = p[1], l = 0, r = len;

            while(l < r) {
                int m = l + (r - l) / 2;
                if(res[m] >= y) r = m;
                else l = m + 1;
            }

            res[l] = y;
            if(l == len) len++;
        }

        return len;
    }

    public int maxPathLength(int[][] coordinates, int k) {
        int mx = coordinates[k][0], my = coordinates[k][1];
        List<int[]> left = new ArrayList<>();
        List<int[]> right = new ArrayList<>();

        for(int[] p : coordinates) {
            if(p[0] < mx && p[1] < my) left.add(p);
            else if(p[0] > mx && p[1] > my) right.add(p);
        }

        return 1 + lis(left) + lis(right);
    }
}