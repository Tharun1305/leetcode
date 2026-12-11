class Solution {
    public int findMinMoves(int[] machines) {
        int total = 0;
        for (int load : machines) {
            total += load;
        }
        int n = machines.length;
        if (total % n != 0) {
            return -1;
        }
        int avg = total / n;
        int ans = 0;
        int sum = 0;
        for (int load : machines) {
            int diff = load - avg;
            sum += diff;
            ans = Math.max(ans, Math.max(Math.abs(sum), diff));
        }
        return ans;
    }
}