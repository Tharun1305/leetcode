class Solution {
    int max = 0;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] freq = new int[26];
        for (char c : letters) ++freq[c - 'a'];
        backtrack(words, score, freq, 0, 0);
        return max;
    }

    private void backtrack(String[] words, int[] score, int[] freq, int index, int total) {
        max = Math.max(max, total);
        for (int i = index; i < words.length; ++i) {
            int value = 0;
            boolean valid = true;
            for (int j = 0; j < words[i].length(); ++j) {
                int c = words[i].charAt(j) - 'a';
                if (--freq[c] < 0) valid = false;
                value += score[c];
            }
            if (valid) backtrack(words, score, freq, i + 1, total + value);
            for (int j = 0; j < words[i].length(); ++j) ++freq[words[i].charAt(j) - 'a'];
        }
    }
}