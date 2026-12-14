class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> ans = new LinkedHashSet<>();

        for (int i = 0; i + 10 <= s.length(); ++i) {
            String sub = s.substring(i, i + 10);
            if (!seen.add(sub)) ans.add(sub);
        }

        return new ArrayList<>(ans);
    }
}