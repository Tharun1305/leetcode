class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) {
            return 9;
        }
        long max = (long) Math.pow(10, n) - 1;
        long min = max / 10;
        for (long half = max; half > min; half--) {
            long palindrome = Long.parseLong(half + new StringBuilder(String.valueOf(half)).reverse().toString());
            for (long i = max; i * i >= palindrome; i--) {
                if (palindrome % i == 0) {
                    return (int) (palindrome % 1337);
                }
            }
        }
        return -1;
    }
}