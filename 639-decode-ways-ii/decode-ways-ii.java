class Solution {
    public int numDecodings(String s) {
        int MOD = 1000000007;
        long first = 1;
        long second = ways(s.charAt(0));
        for (int i = 1; i < s.length(); ++i) {
            long temp = second;
            second = (second * ways(s.charAt(i))) % MOD;
            second = (second + first * ways(s.charAt(i - 1), s.charAt(i))) % MOD;
            first = temp;
        }
        return (int) second;
    }

    private int ways(char ch) {
        if (ch == '*') {
            return 9;
        }
        if (ch == '0') {
            return 0;
        }
        return 1;
    }

    private int ways(char ch1, char ch2) {
        if (ch1 == '*' && ch2 == '*') {
            return 15;
        }
        if (ch1 == '*') {
            return ch2 <= '6' ? 2 : 1;
        }
        if (ch2 == '*') {
            if (ch1 == '1') {
                return 9;
            }
            if (ch1 == '2') {
                return 6;
            }
            return 0;
        }
        int val = (ch1 - '0') * 10 + (ch2 - '0');
        return val >= 10 && val <= 26 ? 1 : 0;
    }
}