class Solution {
    public int numDecodings(String s) {
        if (s.charAt(0) == '0') return 0;
        int n = s.length(), p2 = 1, p1 = 1;
        for (int i = 1; i < n; ++i) {
            int cur = 0;
            if (s.charAt(i) != '0') cur += p1;
            int two = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (two >= 10 && two <= 26) cur += p2;
            p2 = p1;
            p1 = cur;
        }
        return p1;
    }
}