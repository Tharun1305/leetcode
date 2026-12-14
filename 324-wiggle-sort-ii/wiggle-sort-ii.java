class Solution {
    public void wiggleSort(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);

        int n = nums.length;
        int mid = (n - 1) / 2;
        int end = n - 1;

        for (int i = 0; i < n; ++i) {
            nums[i] = (i % 2 == 0) ? arr[mid--] : arr[end--];
        }
    }
}