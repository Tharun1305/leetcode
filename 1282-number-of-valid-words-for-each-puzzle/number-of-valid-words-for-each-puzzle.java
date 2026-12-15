class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); ++i) mask |= 1 << (word.charAt(i) - 'a');
            if (Integer.bitCount(mask) <= 7) freq.merge(mask, 1, Integer::sum);
        }

        List<Integer> ans = new ArrayList<>();
        for (String puzzle : puzzles) {
            int first = 1 << (puzzle.charAt(0) - 'a');
            int mask = 0;
            for (int i = 1; i < puzzle.length(); ++i) mask |= 1 << (puzzle.charAt(i) - 'a');

            int count = 0, sub = mask;
            while (true) {
                count += freq.getOrDefault(sub | first, 0);
                if (sub == 0) break;
                sub = (sub - 1) & mask;
            }
            ans.add(count);
        }
        return ans;
    }
}