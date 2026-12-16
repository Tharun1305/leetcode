class Solution {
    public int countOrders(int n) {
        long ans = 1;
        for (long i = 1; i <= n; ++i) ans = ans * i % 1000000007 * (2 * i - 1) % 1000000007;
        return (int) ans;
    }
}