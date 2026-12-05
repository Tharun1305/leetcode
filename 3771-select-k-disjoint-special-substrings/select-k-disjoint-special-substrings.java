class Solution {
    public boolean maxSubstringLength(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[][] freq = new int[2][26];

        for(int[] a : freq) Arrays.fill(a, -1);

        for(int i = 0; i < n; i++) {
            int x = arr[i] - 'a';
            if(freq[0][x] == -1) freq[0][x] = i;
            freq[1][x] = i;
        }

        for(int i = 0; i < 26; i++) {
            if(freq[0][i] == -1) continue;

            int max = freq[1][i], min = freq[0][i];

            for(int j = freq[0][i]; j <= max; j++) {
                max = Math.max(max, freq[1][arr[j] - 'a']);
                min = Math.min(min, freq[0][arr[j] - 'a']);
            }

            for(int j = freq[0][i]; j >= min; j--)
                min = Math.min(min, freq[0][arr[j] - 'a']);

            freq[0][i] = min;
            freq[1][i] = max;
        }

        int[][] nums = new int[26][2];
        int x = 0;

        for(int i = 0; i < 26; i++) {
            if(freq[0][i] != -1) {
                nums[x][0] = freq[0][i];
                nums[x++][1] = freq[1][i];
            }
        }

        Arrays.sort(nums, 0, x, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] ans = new int[x][2];
        int y = 0;

        for(int i = 0; i < x; i++) {
            if(y == 0) {
                ans[y][0] = nums[i][0];
                ans[y++][1] = nums[i][1];
            }else if(ans[y - 1][1] > nums[i][0]) {
                if(ans[y - 1][1] >= nums[i][1]) {
                    ans[y - 1][0] = nums[i][0];
                    ans[y - 1][1] = nums[i][1];
                }
            }else {
                ans[y][0] = nums[i][0];
                ans[y++][1] = nums[i][1];
            }
        }

        if(y < k) return false;
        return k != 1 || ans[0][0] != 0 || ans[0][1] != n - 1;
    }
}