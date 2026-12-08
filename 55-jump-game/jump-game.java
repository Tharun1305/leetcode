class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        int lastIdx = nums.length - 1;
        for (int i = 0; i < nums.length; ++i) {
            if (i > maxReach) return false;
            int reach = i + nums[i];
            if (reach > maxReach) maxReach = reach;
            if (maxReach >= lastIdx) return true;
        }
        return true;
    }
}