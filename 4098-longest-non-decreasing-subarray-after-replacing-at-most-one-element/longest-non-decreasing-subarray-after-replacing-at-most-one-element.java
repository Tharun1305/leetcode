class Solution {
    public int longestSubarray(int[] A) {
        int n = A.length;
        if (n <= 2) return n;
        
        int[] left = new int[n];
        int[] right = new int[n];
        
        left[0] = 1;
        int maxLeft = 1;
        for (int i = 1; i < n; i++) {
            if (A[i - 1] <= A[i]) {
                left[i] = left[i - 1] + 1;
                if (left[i] > maxLeft) maxLeft = left[i];
            } else {
                left[i] = 1;
            }
        }
        
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (A[i] <= A[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }
        
        int res = Math.min(n, maxLeft + 1);
        for (int i = 1; i < n - 1; i++) {
            if (A[i - 1] <= A[i + 1]) {
                int combined = left[i - 1] + 1 + right[i + 1];
                if (combined > res) res = combined;
            }
        }
        
        return res;
    }
}