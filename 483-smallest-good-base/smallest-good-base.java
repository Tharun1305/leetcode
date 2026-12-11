class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        for (int m = (int) (Math.log(num + 1) / Math.log(2)); m >= 2; --m) {
            long left = 2;
            long right = (long) Math.pow(num, 1.0 / (m - 1)) + 1;
            while (left <= right) {
                long mid = left + (right - left) / 2;
                long sum = 1;
                long cur = 1;
                boolean overflow = false;
                for (int i = 1; i < m; ++i) {
                    if (cur > (num - sum) / mid) {
                        overflow = true;
                        break;
                    }
                    cur *= mid;
                    sum += cur;
                }
                if (overflow || sum > num) {
                    right = mid - 1;
                } else if (sum < num) {
                    left = mid + 1;
                } else {
                    return String.valueOf(mid);
                }
            }
        }
        return String.valueOf(num - 1);
    }
}