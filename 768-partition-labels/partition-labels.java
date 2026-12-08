class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            last[s.charAt(i) - 'a'] = i;
        }
        java.util.List<Integer> ans = new java.util.ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < n; ++i) {
            int charLast = last[s.charAt(i) - 'a'];
            if (charLast > end) end = charLast;
            if (i == end) {
                ans.add(end - start + 1);
                start = i + 1;
            }
        }
        return ans;
    }
}