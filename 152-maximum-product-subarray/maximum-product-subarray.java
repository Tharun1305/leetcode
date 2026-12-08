class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0], minProd = nums[0], ans = nums[0];
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = nums[i] > maxProd * nums[i] ? nums[i] : maxProd * nums[i];
            minProd = nums[i] < minProd * nums[i] ? nums[i] : minProd * nums[i];
            if (maxProd > ans) ans = maxProd;
        }
        return ans;
    }
}