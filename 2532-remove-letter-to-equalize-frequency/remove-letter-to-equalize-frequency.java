class Solution {
    public boolean equalFrequency(String word) {
        int len = word.length();
        int[] count = new int[26];

        for(int i = 0; i < len; ++i)
            count[word.charAt(i) - 'a']++;

        for(int i = 0; i < len; ++i) {
            int x = word.charAt(i) - 'a';
            count[x]--;

            if(equalCount(count)) return true;

            count[x]++;
        }

        return false;
    }

    private boolean equalCount(int[] count) {
        int c = 0;

        for(int i : count) {
            if(i == 0) continue;
            if(c == 0) c = i;
            else if(c != i) return false;
        }

        return true;
    }
}