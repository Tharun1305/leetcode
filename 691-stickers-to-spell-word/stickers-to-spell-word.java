class Solution {
    public int minStickers(String[] stickers, String target) {
        int m = target.length();
        int totalStates = 1 << m;
        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int state = 0; state < totalStates; ++state) {
            if (dp[state] == -1) {
                continue;
            }
            for (String sticker : stickers) {
                int nextState = state;
                for (int i = 0; i < sticker.length(); ++i) {
                    char ch = sticker.charAt(i);
                    for (int j = 0; j < m; ++j) {
                        if (target.charAt(j) == ch && ((nextState >> j) & 1) == 0) {
                            nextState |= (1 << j);
                            break;
                        }
                    }
                }
                if (dp[nextState] == -1 || dp[nextState] > dp[state] + 1) {
                    dp[nextState] = dp[state] + 1;
                }
            }
        }
        return dp[totalStates - 1];
    }
}