class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128];
        int maxLen = 0, start = 0;

        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (lastSeen[c] > start) start = lastSeen[c];
            lastSeen[c] = i + 1;
            if (i - start + 1 > maxLen) maxLen = i - start + 1;
        }

        return maxLen;
    }
}