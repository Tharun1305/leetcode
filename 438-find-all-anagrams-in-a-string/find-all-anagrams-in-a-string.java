class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        java.util.List<Integer> ans = new java.util.ArrayList<>();
        int sLen = s.length();
        int pLen = p.length();
        if (sLen < pLen) return ans;

        int[] pCount = new int[26];
        int[] sCount = new int[26];
        for (int i = 0; i < pLen; ++i) {
            ++pCount[p.charAt(i) - 'a'];
            ++sCount[s.charAt(i) - 'a'];
        }

        if (java.util.Arrays.equals(pCount, sCount)) {
            ans.add(0);
        }

        for (int i = pLen; i < sLen; ++i) {
            ++sCount[s.charAt(i) - 'a'];
            --sCount[s.charAt(i - pLen) - 'a'];
            if (java.util.Arrays.equals(pCount, sCount)) {
                ans.add(i - pLen + 1);
            }
        }

        return ans;
    }
}