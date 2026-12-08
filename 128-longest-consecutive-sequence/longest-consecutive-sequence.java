class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        java.util.Set<Integer> set = new java.util.HashSet<>(nums.length * 2);
        for (int num : nums) set.add(num);
        int longest = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int curr = num;
                int len = 1;
                while (set.contains(curr + 1)) {
                    ++curr;
                    ++len;
                }
                if (len > longest) longest = len;
            }
        }
        return longest;
    }
}