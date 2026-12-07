class Solution {
    public int minimumBuckets(String hamsters) {
        boolean h = false;
        int c = 0, n = hamsters.length();
        for (int i = 0; i < n; ++i) {
            if (hamsters.charAt(i) == 'H') {
                if (h && i >= 2 && hamsters.charAt(i - 1) == '.') { h = false; continue; }
                if ((i == 0 || hamsters.charAt(i - 1) == 'H') && (i == n - 1 || hamsters.charAt(i + 1) == 'H')) return -1;
                ++c;
                h = (i + 1 < n && hamsters.charAt(i + 1) == '.');
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') h = false;
        }
        return c;
    }
}