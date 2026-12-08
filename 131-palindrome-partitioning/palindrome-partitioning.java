class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new java.util.ArrayList<>();
        backtrack(s, 0, new java.util.ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(String s, int start, List<String> path, List<List<String>> ans) {
        if (start == s.length()) {
            ans.add(new java.util.ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); ++end) {
            if (!isPalindrome(s, start, end)) continue;
            path.add(s.substring(start, end + 1));
            backtrack(s, end + 1, path, ans);
            path.remove(path.size() - 1);
        }
    }

    private boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }
}