class Solution {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        Arrays.sort(arr2);
        int m = 0;
        for (int x : arr2) if (m == 0 || arr2[m - 1] != x) arr2[m++] = x;

        TreeMap<Integer, Integer> dp = new TreeMap<>();
        dp.put(-1, 0);

        for (int x : arr1) {
            TreeMap<Integer, Integer> next = new TreeMap<>();
            for (Map.Entry<Integer, Integer> e : dp.entrySet()) {
                int prev = e.getKey(), cost = e.getValue();
                if (x > prev) next.merge(x, cost, Math::min);
                int l = 0, r = m;
                while (l < r) {
                    int mid = (l + r) >>> 1;
                    if (arr2[mid] <= prev) l = mid + 1;
                    else r = mid;
                }
                if (l < m) next.merge(arr2[l], cost + 1, Math::min);
            }
            if (next.isEmpty()) return -1;
            dp = new TreeMap<>();
            int best = Integer.MAX_VALUE;
            for (Map.Entry<Integer, Integer> e : next.entrySet()) {
                if (e.getValue() < best) {
                    best = e.getValue();
                    dp.put(e.getKey(), best);
                }
            }
        }
        return dp.isEmpty() ? -1 : Collections.min(dp.values());
    }
}