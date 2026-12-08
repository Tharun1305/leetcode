class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        java.util.Map<String, java.util.List<String>> map = new java.util.HashMap<>();
        int[] freq = new int[26];
        StringBuilder keyBuilder = new StringBuilder();
        for (String s : strs) {
            java.util.Arrays.fill(freq, 0);
            int len = s.length();
            for (int i = 0; i < len; ++i) {
                ++freq[s.charAt(i) - 'a'];
            }
            keyBuilder.setLength(0);
            for (int i = 0; i < 26; ++i) {
                keyBuilder.append('#').append(freq[i]);
            }
            String key = keyBuilder.toString();
            map.computeIfAbsent(key, k -> new java.util.ArrayList<>()).add(s);
        }
        return new java.util.ArrayList<>(map.values());
    }
}