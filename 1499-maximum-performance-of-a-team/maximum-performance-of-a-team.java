class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] engineers = new int[n][2];
        for (int i = 0; i < n; ++i) {
            engineers[i][0] = efficiency[i];
            engineers[i][1] = speed[i];
        }
        Arrays.sort(engineers, (a, b) -> Integer.compare(b[0], a[0]));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long sum = 0, max = 0, mod = 1_000_000_007L;
        for (int[] e : engineers) {
            pq.offer(e[1]);
            sum += e[1];
            if (pq.size() > k) sum -= pq.poll();
            max = Math.max(max, sum * e[0]);
        }
        return (int)(max % mod);
    }
}
