class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>();
        int maxFreq = 0;
        for (int num : nums) {
            int c = freq.getOrDefault(num, 0) + 1;
            freq.put(num, c);
            if (c > maxFreq) maxFreq = c;
        }
        @SuppressWarnings("unchecked")
        java.util.List<Integer>[] buckets = new java.util.List[maxFreq + 1];
        for (java.util.Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int count = entry.getValue();
            if (buckets[count] == null) buckets[count] = new java.util.ArrayList<>();
            buckets[count].add(entry.getKey());
        }
        int[] ans = new int[k];
        int idx = 0;
        for (int f = maxFreq; f >= 1 && idx < k; --f) {
            java.util.List<Integer> bucket = buckets[f];
            if (bucket != null) {
                for (int i = 0; i < bucket.size() && idx < k; ++i) {
                    ans[idx++] = bucket.get(i);
                }
            }
        }
        return ans;
    }
}