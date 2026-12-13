class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        int[] rightMin = new int[n];
        rightMin[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMin[i] = Math.min(arr[i], rightMin[i + 1]);
        }
        int chunks = 0;
        int leftMax = arr[0];
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > leftMax) {
                leftMax = arr[i];
            }
            if (leftMax <= rightMin[i + 1]) {
                chunks++;
            }
        }
        return chunks + 1;
    }
}