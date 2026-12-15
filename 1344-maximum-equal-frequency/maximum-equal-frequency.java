class Solution {
    public int maxEqualFreq(int[] nums) {
        int[] freq = new int[100001];
        int[] count = new int[100001];
        int maxFreq = 0, ans = 0;

        for (int i = 0; i < nums.length; ++i) {
            int x = nums[i];

            if (freq[x] > 0) count[freq[x]]--;

            freq[x]++;
            count[freq[x]]++;
            maxFreq = Math.max(maxFreq, freq[x]);

            int len = i + 1;

            if (maxFreq == 1 || maxFreq * count[maxFreq] + 1 == len && count[1] == 1 || (maxFreq - 1) * (count[maxFreq - 1] + 1) + 1 == len && count[maxFreq] == 1) {
                ans = len;
            }
        }

        return ans;
    }
}