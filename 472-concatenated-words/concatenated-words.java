class Solution {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> dict = new HashSet<>(Arrays.asList(words));
        List<String> res = new ArrayList<>();
        for (String word : words) {
            int n = word.length();
            if (n == 0) {
                continue;
            }
            boolean[] dp = new boolean[n + 1];
            dp[0] = true;
            for (int i = 0; i < n; ++i) {
                if (!dp[i]) {
                    continue;
                }
                for (int j = i + 1; j <= n; ++j) {
                    if (j - i < n && dict.contains(word.substring(i, j))) {
                        dp[j] = true;
                    }
                }
                if (dp[n]) {
                    res.add(word);
                    break;
                }
            }
        }
        return res;
    }
}