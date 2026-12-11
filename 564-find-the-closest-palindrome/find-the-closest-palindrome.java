class Solution {
    public String nearestPalindromic(String n) {
        int len = n.length();
        int i = len % 2 == 0 ? len / 2 - 1 : len / 2;
        long firstHalf = Long.parseLong(n.substring(0, i + 1));
        List<Long> candidates = new ArrayList<>();
        candidates.add(halfToPalindrome(firstHalf, len % 2 == 0));
        candidates.add(halfToPalindrome(firstHalf + 1, len % 2 == 0));
        candidates.add(halfToPalindrome(firstHalf - 1, len % 2 == 0));
        candidates.add((long) Math.pow(10, len - 1) - 1);
        candidates.add((long) Math.pow(10, len) + 1);
        long diff = Long.MAX_VALUE;
        long res = 0;
        long nl = Long.parseLong(n);
        for (long cand : candidates) {
            if (cand == nl) {
                continue;
            }
            if (Math.abs(cand - nl) < diff) {
                diff = Math.abs(cand - nl);
                res = cand;
            } else if (Math.abs(cand - nl) == diff) {
                res = Math.min(res, cand);
            }
        }
        return String.valueOf(res);
    }

    private long halfToPalindrome(long left, boolean even) {
        long res = left;
        if (!even) {
            left = left / 10;
        }
        while (left > 0) {
            res = res * 10 + (left % 10);
            left /= 10;
        }
        return res;
    }
}